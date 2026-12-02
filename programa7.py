#!/usr/bin/env python3
"""PSP2.1 Programa 7: análisis de correlación y regresión lineal."""

from dataclasses import dataclass
import argparse
import math


def _betacf(a: float, b: float, x: float) -> float:
    """Fracción continua para la beta incompleta (Numerical Recipes)."""
    qab, qap, qam = a + b, a + 1.0, a - 1.0
    c, d = 1.0, 1.0 - qab * x / qap
    tiny = 1e-300
    if abs(d) < tiny:
        d = tiny
    d = 1.0 / d
    h = d
    for m in range(1, 201):
        m2 = 2 * m
        aa = m * (b - m) * x / ((qam + m2) * (a + m2))
        d = 1.0 + aa * d
        if abs(d) < tiny:
            d = tiny
        c = 1.0 + aa / c
        if abs(c) < tiny:
            c = tiny
        d = 1.0 / d
        h *= d * c
        aa = -(a + m) * (qab + m) * x / ((a + m2) * (qap + m2))
        d = 1.0 + aa * d
        if abs(d) < tiny:
            d = tiny
        c = 1.0 + aa / c
        if abs(c) < tiny:
            c = tiny
        d = 1.0 / d
        delta = d * c
        h *= delta
        if abs(delta - 1.0) < 3e-14:
            break
    return h


def _ibeta(a: float, b: float, x: float) -> float:
    if x <= 0.0:
        return 0.0
    if x >= 1.0:
        return 1.0
    front = math.exp(math.lgamma(a + b) - math.lgamma(a) - math.lgamma(b)
                     + a * math.log(x) + b * math.log1p(-x))
    if x < (a + 1.0) / (a + b + 2.0):
        return front * _betacf(a, b, x) / a
    return 1.0 - front * _betacf(b, a, 1.0 - x) / b


def t_cdf(t: float, dof: int) -> float:
    """CDF de Student t, calculada con beta incompleta regularizada."""
    if dof <= 0:
        raise ValueError("Los grados de libertad deben ser positivos.")
    x = dof / (dof + t * t)
    tail = 0.5 * _ibeta(dof / 2.0, 0.5, x)
    return 1.0 - tail if t >= 0 else tail


def t_quantile(probability: float, dof: int) -> float:
    if not 0.0 < probability < 1.0:
        raise ValueError("La probabilidad debe estar entre 0 y 1.")
    if probability == 0.5:
        return 0.0
    sign = 1.0 if probability > 0.5 else -1.0
    target = probability if sign > 0 else 1.0 - probability
    lo, hi = 0.0, 1.0
    while t_cdf(hi, dof) < target:
        hi *= 2.0
    for _ in range(100):
        mid = (lo + hi) / 2.0
        if t_cdf(mid, dof) < target:
            lo = mid
        else:
            hi = mid
    return sign * (lo + hi) / 2.0


@dataclass(frozen=True)
class Analysis:
    n: int
    r: float
    r_squared: float
    t_stat: float
    tail_area: float
    intercept: float
    slope: float
    estimate_x: float
    prediction: float
    residual_sd: float
    interval_range: float
    upper: float
    lower: float


def analyze(x: list[float], y: list[float], estimate_x: float) -> Analysis:
    if len(x) != len(y):
        raise ValueError("x e y deben tener la misma cantidad de valores.")
    n = len(x)
    if n < 3:
        raise ValueError("Se requieren al menos tres pares de datos.")
    if not all(math.isfinite(v) for v in (*x, *y, estimate_x)):
        raise ValueError("Todos los valores deben ser números finitos.")
    xm, ym = sum(x) / n, sum(y) / n
    sxx = sum((v - xm) ** 2 for v in x)
    syy = sum((v - ym) ** 2 for v in y)
    if sxx == 0.0 or syy == 0.0:
        raise ValueError("No se puede calcular la correlación si x o y no varían.")
    sxy = sum((a - xm) * (b - ym) for a, b in zip(x, y))
    r = max(-1.0, min(1.0, sxy / math.sqrt(sxx * syy)))
    r2 = r * r
    if r2 >= 1.0:
        t_stat = math.copysign(math.inf, r)
        tail_area = 0.0
    else:
        t_stat = r * math.sqrt((n - 2) / (1.0 - r2))
        tail_area = 2.0 * (1.0 - t_cdf(abs(t_stat), n - 2))
    slope = sxy / sxx
    intercept = ym - slope * xm
    prediction = intercept + slope * estimate_x
    residual_ss = sum((b - (intercept + slope * a)) ** 2 for a, b in zip(x, y))
    residual_sd = math.sqrt(residual_ss / (n - 2))
    t70 = t_quantile(0.85, n - 2)
    interval_range = t70 * residual_sd * math.sqrt(
        1.0 + 1.0 / n + (estimate_x - xm) ** 2 / sxx
    )
    return Analysis(n, r, r2, t_stat, tail_area, intercept, slope,
                    estimate_x, prediction, residual_sd, interval_range,
                    prediction + interval_range, prediction - interval_range)


DATA = [
    (130, 163, 186, 15.0), (650, 765, 699, 69.9),
    (99, 141, 132, 6.5), (150, 166, 272, 22.4),
    (128, 137, 291, 28.4), (302, 355, 331, 65.9),
    (95, 136, 199, 19.4), (945, 1206, 1890, 198.7),
    (368, 433, 788, 38.8), (961, 1130, 1601, 138.2),
]


def show(label: str, result: Analysis) -> None:
    print(f"\n{label} (n={result.n})")
    for name, value in (("r", result.r), ("r²", result.r_squared),
                        ("t", result.t_stat), ("área de cola", result.tail_area),
                        ("intercepto", result.intercept), ("pendiente", result.slope),
                        ("predicción", result.prediction),
                        ("desv. estándar residual", result.residual_sd),
                        ("rango 70%", result.interval_range),
                        ("UPI 70%", result.upper), ("LPI 70%", result.lower)):
        print(f"  {name:27s} {value:.9f}")


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--demo", action="store_true", help="ejecuta los cuatro casos del PDF")
    args = parser.parse_args()
    if not args.demo:
        parser.print_help()
        return
    x = [row[0] for row in DATA]
    show("Prueba 1: tamaño estimado → tamaño real añadido/modificado",
         analyze(x, [r[2] for r in DATA], 386))
    show("Prueba 2: tamaño estimado → horas reales",
         analyze(x, [r[3] for r in DATA], 386))
    x_small = x[2:6]
    show("Prueba 3: programas 3–6; tamaño real; estimación para programa 7",
         analyze(x_small, [r[2] for r in DATA[2:6]], x[6]))
    show("Prueba 4: programas 3–6; horas reales; estimación para programa 7",
         analyze(x_small, [r[3] for r in DATA[2:6]], x[6]))


if __name__ == "__main__":
    main()
