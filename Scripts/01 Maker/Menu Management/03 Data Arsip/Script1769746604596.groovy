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

WebUI.click(findTestObject('Maker/Dashboard/Management/dataArsip'))

WebUI.click(findTestObject('Maker/Menu Data Arsip/LastPage'))

WebUI.click(findTestObject('Maker/Menu Data Arsip/ArsipList'))

WebUI.click(findTestObject('Maker/Menu Data Arsip/Btn_Ubah'))

WebUI.delay(3)

WebUI.setText(findTestObject('Maker/Menu Data Arsip/NamaArsip'), 'Arsip Test ubah')

WebUI.scrollToElement(findTestObject('Maker/Menu Data Arsip/Btn_UbahSimpan'), 0)

WebUI.click(findTestObject('Maker/Menu Data Arsip/Btn_UbahSimpan'))

WebUI.delay(3)

WebUI.waitForAlert(10)

WebUI.acceptAlert()

WebUI.click(findTestObject('Maker/Menu Data Arsip/LastPage'))

WebUI.click(findTestObject('Maker/Menu Data Arsip/ArsipList'))

WebUI.scrollToElement(findTestObject('Maker/Menu Data Arsip/Btn_Pengambilan'), 0)

WebUI.click(findTestObject('Maker/Menu Data Arsip/Btn_Pengambilan'))

WebUI.delay(3)

WebUI.setText(findTestObject('Maker/Menu Data Arsip/input_NamaPengambilan'), 'Suukron')

WebUI.setText(findTestObject('Maker/Menu Data Arsip/inputKeperluan'), 'Reporting')

WebUI.click(findTestObject('Maker/Menu Data Arsip/BtnSimpan_Pengambilan'))

WebUI.waitForAlert(10)

WebUI.acceptAlert()

WebUI.closeBrowser()

