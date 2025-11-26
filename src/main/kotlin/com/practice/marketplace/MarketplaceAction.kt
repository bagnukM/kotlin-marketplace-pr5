package com.practice.marketplace

/**
 * Abstract class representing an action in the marketplace.
 * It defines a method to execute the action on a cart, optionally with a product.
 */
abstract class MarketplaceAction {
    abstract fun execute(cart: Cart, product: Product? = null)
}

/**
 * Concrete action to add a product to the cart.
 * It overrides the execute method to perform the addition and print a confirmation message.
 *
 * If the product is null, no action is taken.
 *
 * @param cart The shopping cart to which the product will be added.
 * @param product The product to be added to the cart.
 */
class AddProductAction : MarketplaceAction() {
    override fun execute(cart: Cart, product: Product?) {
        if (product != null) {
            cart.addProduct(product)
            println("${product.name} added to cart.")
        }
    }
}

/**
 * Concrete action to remove a product from the cart.
 * It overrides the execute method to perform the removal and print a confirmation message.
 *
 * If the product is null, no action is taken.
 *
 * @param cart The shopping cart from which the product will be removed.
 * @param product The product to be removed from the cart.
 */
class RemoveProductAction : MarketplaceAction() {
    override fun execute(cart: Cart, product: Product?) {
        if (product != null) {
            cart.removeProduct(product)
            println("${product.name} removed from cart.")
        }
    }
}

/**
 * Concrete action to view the cart.
 * It prints cart contents using Cart.printCart().
 *
 * @param cart The shopping cart to be displayed.
 */
class ViewCartAction : MarketplaceAction() {
    override fun execute(cart: Cart, product: Product?) {
        cart.printCart()
    }
}
