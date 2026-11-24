package ca.towerpulse.gameplay.rules

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UpgradeShopCatalogTest {
    @Test fun idAndEnabled() {
        assertEquals("upgrade_shop_catalog", UpgradeShopCatalog.ID)
        assertTrue(UpgradeShopCatalog.enabled())
    }
}
