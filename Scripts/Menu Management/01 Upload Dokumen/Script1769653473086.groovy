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

WebUI.click(findTestObject('Maker/Dashboard/Management/uploadDokumen'))

WebUI.setText(findTestObject('Maker/Menu Upload Dokumen/namaArsip'), 'Arsip Test')

WebUI.setText(findTestObject('Maker/Menu Upload Dokumen/dropdownKategori'), 'Public')

WebUI.sendKeys(findTestObject('Maker/Menu Upload Dokumen/dropdownKategori'), Keys.chord(Keys.ENTER))

WebUI.click(findTestObject('Maker/Menu Upload Dokumen/dropdownTahun'))

WebUI.setText(findTestObject('Maker/Menu Upload Dokumen/dropdownTahun'), '2026')

WebUI.sendKeys(findTestObject('Maker/Menu Upload Dokumen/dropdownTahun'), Keys.chord(Keys.ENTER))

WebUI.click(findTestObject('Maker/Menu Upload Dokumen/simpanYes'))

WebUI.uploadFile(findTestObject('Maker/Menu Upload Dokumen/UnggahFile'), 'C:/Users/ACER/Downloads/Sample Dokumen/sample.pdf')

WebUI.setText(findTestObject('Maker/Menu Upload Dokumen/inputKeterangan'), 'testing lanjut')

WebUI.setText(findTestObject('Maker/Menu Upload Dokumen/dropdownLabel'), 'testingqa')

WebUI.sendKeys(findTestObject('Maker/Menu Upload Dokumen/dropdownLabel'), Keys.chord(Keys.ENTER))

WebUI.click(findTestObject('Maker/Menu Upload Dokumen/BtnSubmit'))

WebUI.waitForAlert(10)

WebUI.acceptAlert()

WebUI.closeBrowser()

