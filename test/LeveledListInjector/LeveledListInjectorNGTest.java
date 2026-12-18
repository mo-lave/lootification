/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package LeveledListInjector;

import org.testng.Assert;
import org.testng.annotations.Test;
import skyproc.Mod;
import skyproc.SPImporter;

/**
 *
 * @author mo-lave
 */
public class LeveledListInjectorNGTest {
    @Test
    public void testProcessXML_NullGameInstallLocation_ThrowsError() {
        Mod merger = null;
        Mod patch = null;
        SPImporter importer = SPImporter.createDefaultImporter(null, null);
        LeveledListInjector instance = new LeveledListInjector(importer);
        Assert.assertThrows(() -> instance.processXML(merger, patch));
    }
}
