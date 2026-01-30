import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser('https://staging.logistic.web.brinesia.app/')

WebUI.setText(findTestObject('Maker/Login/input_Email'), 'brinsave.logistic.maker')

WebUI.click(findTestObject('Maker/Login/button_Masuk'))

WebUI.waitForAlert(10)

WebUI.acceptAlert()

WebUI.setText(findTestObject('Maker/Login/token_otp'), '123456')

WebUI.click(findTestObject('Maker/Dashboard/burgerMenu'))

WebUI.click(findTestObject('Maker/Dashboard/closePopup'))

WebUI.click(findTestObject('Maker/Dashboard/Menu BrinSave'))

WebUI.click(findTestObject('Maker/Dashboard/Management/SubMenu Management'))

WebUI.click(findTestObject('Maker/Dashboard/Management/pemindahan'))

WebUI.click(findTestObject('Maker/Dashboard/Management/pemindahanRak'))

//WebUI.executeJavaScript('document.evaluate("//a[text()=\'Rak\']", document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue.click();', null)
WebUI.click(findTestObject('Maker/Menu Pemindahan/Rak/Btn_Tambah'))

WebUI.delay(2)

WebUI.setText(findTestObject('Maker/Menu Pemindahan/Rak/dropdownKodeLokasi'), 'BDG')

WebUI.sendKeys(findTestObject('Maker/Menu Pemindahan/Rak/dropdownKodeLokasi'), Keys.chord(Keys.ENTER))

WebUI.click(findTestObject('Maker/Menu Pemindahan/Rak/Ikon_Rak'))

WebUI.setText(findTestObject('Maker/Menu Pemindahan/Rak/dropdown_AlasanPindah'), 'Penyesuaian')

WebUI.sendKeys(findTestObject('Maker/Menu Pemindahan/Rak/dropdown_AlasanPindah'), Keys.chord(Keys.ENTER))

WebUI.setText(findTestObject('Maker/Menu Pemindahan/Rak/dropdown_LokasiBaru'), 'Budi Luhur')

WebUI.sendKeys(findTestObject('Maker/Menu Pemindahan/Rak/dropdown_LokasiBaru'), Keys.chord(Keys.ENTER))

WebUI.setText(findTestObject('Maker/Menu Pemindahan/Rak/Input_Keterangan'), 'Report Pengajuan')

WebUI.sendKeys(findTestObject('Maker/Menu Pemindahan/Rak/Input_Keterangan'), Keys.chord(Keys.ENTER))

WebUI.setText(findTestObject('Maker/Menu Pemindahan/Rak/dropdown_Checker'), 'BrinsaveLogisticChecker')

WebUI.sendKeys(findTestObject('Maker/Menu Pemindahan/Rak/dropdown_Checker'), Keys.chord(Keys.ENTER))

WebUI.setText(findTestObject('Maker/Menu Pemindahan/Rak/dropdown_Signer'), 'BrinsaveLogisticSigner')

WebUI.sendKeys(findTestObject('Maker/Menu Pemindahan/Rak/dropdown_Signer'), Keys.chord(Keys.ENTER))

WebUI.click(findTestObject('Maker/Menu Pemindahan/Rak/Btn_Simpan'))

WebUI.waitForAlert(10)

WebUI.acceptAlert()

WebUI.closeBrowser()

