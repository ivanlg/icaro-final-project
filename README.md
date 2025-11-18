# Trabajo final

Para el punto número dos del enunciado, elegí la página https://www.saucedemo.com/; es un e-commerce similar a https://opencart.abstracta.us/.
Las features que testeo en SauceDemo son "login" y "add to shopping cart".

## Estructura y convención de carpetas

Para evitar confusiones, todas las pages, step definitions y features de SauceDemo y OpenCart están separadas en carpetas diferentes por aplicación. Esto facilita mantener clases con el mismo nombre en ambos proyectos (por ejemplo `LoginPage` o `ShoppingCartSteps`) sin colisiones y hace claro dónde buscar o añadir código.

Ejemplo de organización (rutas relativas dentro del proyecto):

```
src/main/java/com/ivanbazan/pages/
	opencart/
		LoginPage.java
		ProductPage.java
	saucedemo/
		LoginPage.java
		ProductPage.java
	common/
		BasePage.java        # clases base/compartidas

test/java/stepdefinitions/
	opencart/
		LoginSteps.java
		ShoppingCartSteps.java
	saucedemo/
		LoginSteps.java
		ShoppingCartSteps.java

test/resources/features/
	opencart/
		login.feature
		shopping-cart.feature
	saucedemo/
		login.feature
		shopping-cart.feature
```

### Para ejecutar todos los tests

```
    mvn test
```

### Para ejecutar solo los tests de SauceDemo

```
    mvn -Dtest=runners.SaucedemoTestRunner test
```

### Para ejecutar solo los tests de Opencart

```
    mvn -Dtest=runners.OpencartTestRunner test
```
