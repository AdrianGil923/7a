# Logic Specification

Sea cada fila de diseño `aᵢ = [1,wᵢ,xᵢ,yᵢ]`. Acumular `A = Σ(aᵢᵀaᵢ)` y `b = Σ(aᵢᵀzᵢ)`; resolver `Aβ=b` por eliminación gaussiana con intercambio de pivote máximo y sustitución hacia atrás. Esto es una forma sistemática de resolver el sistema simultáneo de mínimos cuadrados.

Para cada fila, `eᵢ=zᵢ−(β0+β1wᵢ+β2xᵢ+β3yᵢ)` y `SSE=Σeᵢ²`; `σ=sqrt(SSE/(n−4))`. Para hallar t, Simpson aproxima la integral de la densidad de Student y bisección busca el x cuya integral de 0 a x vale 0.35. El rango usa las medias y sumas de cuadrados centrados de las tres categorías LOC indicadas por el Assignment Kit. Finalmente, UPI/LPI son estimación más/menos rango.

**Nota:** se aplica literalmente la fórmula del kit, que suma los tres términos marginales de LOC; no se sustituye por una fórmula matricial distinta.
