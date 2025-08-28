#language: es
Característica: : Product - store
  @test
  Esquema del escenario: : : Validación del precio de un producto
   Dado estoy en la pagina de la tienda
    Y me logueo con mi usuario: "<user>" y contraseña: "<password>"
    Cuando navego a la categoria "<category>" y subcategoria "<sub_category>"
    Y agrego 2 unidades del primer producto del carrito
    Entonces valido en el popup la confirmación del producto agregado
    Y valido en el popup que el monto total sea calculado correctamente
    Cuando finalizo la compra
    Entonces valido el titulo de la pagina del carrito
    Y vuelvo a validar el calculo del precio del carrito
    Ejemplos:
    | user                          | password     | category | sub_category |
    | andrebarbozacalle@hotmail.com | Sap$4hana000 | CLOTHES  | MEN          |
    | bb58@hotmail.com              | Sapito458    | CLOTHES  | MEN          |
    | andrebarbozacalle@hotmail.com | Sap$4hana000 | Autos    | Hyundai      |