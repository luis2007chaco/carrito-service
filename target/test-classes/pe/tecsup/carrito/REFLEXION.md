# Reflexión — TDD vs Desarrollo Tradicional

**¿Qué hubiera pasado si hubieras escrito el código de CartService completo antes de las pruebas? ¿Qué habrías perdido?**

Si hubiera escrito CartService completo antes de las pruebas, habría perdido la guía que las pruebas ofrecen durante el diseño. Al escribir primero el código, es fácil implementar lo que "parece correcto" sin verificar cada regla de negocio de forma explícita. Con TDD, cada prueba que falla me señala exactamente qué falta y por qué, evitando suposiciones incorrectas.

También habría perdido confianza al refactorizar: sin pruebas previas, cualquier cambio en CartService podría romper un comportamiento sin saberlo. El ciclo Red → Green → Refactor garantiza que el código siga cumpliendo las 9 reglas después de cada limpieza.

Finalmente, el desarrollo tradicional tiende a producir código difícil de probar. TDD obliga a diseñar clases simples y con responsabilidades claras desde el inicio.