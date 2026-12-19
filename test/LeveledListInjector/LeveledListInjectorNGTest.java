/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package LeveledListInjector;

import LeveledListInjector.YourSaveFile.Settings;
import java.io.IOException;
import java.nio.file.Path;
import javax.xml.parsers.ParserConfigurationException;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.xml.sax.SAXException;
import skyproc.GRUP;
import skyproc.GRUP_TYPE;
import skyproc.Mod;
import skyproc.ModListing;
import skyproc.SPGlobal;
import skyproc.SPImporter;
import skyproc.WEAP;
import skyproc.exceptions.BadMod;
import skyproc.exceptions.MissingMaster;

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
        Assert.assertThrows(() -> instance.processXML(merger, patch, null));
    }
    
    @Test
    public void testProcessXML_NullGameInstallLocation_ReadsLootifiedCreationClubMod() throws IOException, ParserConfigurationException, SAXException, BadMod, MissingMaster {
        Mod patch = new Mod("LLI.esp", false);
        SPGlobal.setGlobalPatch(patch);
        Mod merger = new Mod("LLIMerger.esp", false);
        var installationDirectory = Path.of("Validation Files", "TestGameInstallation").toString();
        var modManagerProfileDirectory = Path.of("Validation Files", "ModOrganizerTestInstance", "profiles", "Test").toString();
        SPImporter importer = SPImporter.createDefaultImporter(installationDirectory, modManagerProfileDirectory);
        importer.importMod(new ModListing("Skyrim.esm", true), 0, installationDirectory, true, GRUP_TYPE.WEAP);
        importer.importMod(new ModListing("Update.esm", true), 1, installationDirectory, true, GRUP_TYPE.WEAP);
        importer.importMod(new ModListing("Dawnguard.esm", true), 2, installationDirectory, true, GRUP_TYPE.WEAP);
        importer.importMod(new ModListing("HearthFires.esm", true), 3, installationDirectory, true, GRUP_TYPE.WEAP);
        importer.importMod(new ModListing("Dragonborn.esm", true), 4, installationDirectory, true, GRUP_TYPE.WEAP);
        
        var modListing = new ModListing("ccBGSSSE000-Dummy.esm", false);
        var mod = new Mod(modListing);
        var weapon = patch.makeCopy(new WEAP(), "DMMY_IronSword");
        //mod.addGRUP(new WEAP());
        mod.addRecord(weapon);
        merger.addAsOverrides(mod, GRUP_TYPE.WEAP);
        
        importer.importMod(modListing, 5, installationDirectory, true, GRUP_TYPE.WEAP);
        
        LeveledListInjector instance = new LeveledListInjector(importer);
        var customLootification = Path.of("Validation Files", "CustomXML", "Custom.xml").toFile();
        LeveledListInjector.activeMods.add(mod);
        LeveledListInjector.save.Add(Settings.SKIP_INACTIVE_MODS, false);
        LeveledListInjector.save.Add(Settings.LOOTIFY_DRAGONBORN, false);
        instance.processXML(merger, patch, customLootification);
        
        Assert.assertFalse(patch.getWeapons().isEmpty());
    }
}
