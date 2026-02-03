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
import com.kms.katalon.core.util.KeywordUtil
import org.apache.poi.ss.usermodel.*
import org.apache.poi.xssf.usermodel.XSSFWorkbook

WebUI.openBrowser('https://staging.logistic.web.brinesia.app/')

WebUI.setText(findTestObject('Maker/Login/input_Email'), 'brinsave.logistic.maker2')

WebUI.click(findTestObject('Maker/Login/button_Masuk'))

WebUI.waitForAlert(10)

WebUI.acceptAlert()

WebUI.setText(findTestObject('Maker/Login/token_otp'), '123456')

WebUI.click(findTestObject('Maker/Dashboard/burgerMenu'))

WebUI.click(findTestObject('Maker/Dashboard/closePopup'))

WebUI.click(findTestObject('Maker/Dashboard/Menu BrinSave'))

WebUI.click(findTestObject('Maker/Dashboard/Menu Report'))

WebUI.click(findTestObject('Maker/Report/dropdown_Kategori'))

WebUI.click(findTestObject('Maker/Report/Opsi_Kategori'))

WebUI.click(findTestObject('Maker/Report/dropdown_UnitKerja'))

WebUI.click(findTestObject('Maker/Report/Opsi_UnitKerja'))

WebUI.click(findTestObject('Maker/Report/dropdown_PilihLokasi'))

WebUI.click(findTestObject('Maker/Report/Opsi_Lokasi'))

WebUI.click(findTestObject('Maker/Report/dropdown_Rak'))

WebUI.click(findTestObject('Maker/Report/Opsi_Rak'))

WebUI.click(findTestObject('Maker/Report/Ikon_Datepicker'))

WebUI.waitForElementClickable(findTestObject('Maker/Report/Opsi_PilihTanggal1'), 5)

WebUI.click(findTestObject('Maker/Report/previous_month'))

WebUI.click(findTestObject('Maker/Report/Opsi_PilihTanggal1'))

WebUI.click(findTestObject('Maker/Report/Opsi_PilihTanggal2'))

WebUI.click(findTestObject('Maker/Report/Btn_Proses'))

WebUI.waitForAlert(10)

WebUI.acceptAlert()

WebUI.delay(5)
// ======================
// 1. AMBIL FILE EXCEL TERBARU
// ======================
String downloadDir = System.getProperty("user.home") + "/Downloads"
File dir = new File(downloadDir)

File latestFile = null
int retry = 0

while (retry < 15 && latestFile == null) {
    List<File> files = dir.listFiles()?.findAll {it.name.toLowerCase().contains("report")&& it.name.endsWith(".xlsx")}

    if (files && !files.isEmpty()) {
        latestFile = files.sort { -it.lastModified() }.first()
        break
    }

    WebUI.delay(2)
    retry++
}

assert latestFile != null : "❌ File report tidak ditemukan di folder Downloads"

String filePath = latestFile.getAbsolutePath()

// 🔹 LOG VIEWER
WebUI.comment("📄 File ditemukan: ${latestFile.name}")

// ======================
// 2. BACA EXCEL
// ======================
Workbook workbook = new XSSFWorkbook(new FileInputStream(filePath))
Sheet sheet = workbook.getSheetAt(0)
DataFormatter formatter = new DataFormatter()

// ======================
// 3. CARI HEADER & KOLOM KODE ARSIP
// ======================
int headerRowIndex = -1
int kodeColIndex = -1

for (int i = 0; i <= sheet.getLastRowNum(); i++) {
    Row row = sheet.getRow(i)
    if (!row) continue

    for (int c = 0; c < row.getLastCellNum(); c++) {
        String cellVal = formatter.formatCellValue(row.getCell(c))
        if (cellVal.equalsIgnoreCase("Kode Arsip")) {
            headerRowIndex = i
            kodeColIndex = c
            break
        }
    }
    if (headerRowIndex != -1) break
}

assert headerRowIndex != -1 : "❌ Header 'Kode Arsip' tidak ditemukan"

// ======================
// 4. HITUNG TOTAL DATA
// ======================
int totalData = sheet.getLastRowNum() - headerRowIndex
WebUI.comment("📊 Total data (tanpa header): ${totalData}")

// ======================
// 5. CARI DATA TARGET
// ======================
String targetKode = "BNBS2601001050"
boolean found = false
int foundRowExcel = -1
int nomorUrut = -1

for (int i = headerRowIndex + 1; i <= sheet.getLastRowNum(); i++) {
    Row row = sheet.getRow(i)
    if (!row) continue

    String kode = formatter.formatCellValue(row.getCell(kodeColIndex)).trim()

    if (kode.equalsIgnoreCase(targetKode)) {
        found = true
        foundRowExcel = i + 1           // Excel (1-based)
        nomorUrut = i - headerRowIndex  // Urutan tabel
        break
    }
}

if (!found) {
    KeywordUtil.markFailed("❌ Data ${targetKode} TIDAK ditemukan di Excel")
} else {

	KeywordUtil.markPassed("📄 File ditemukan: ${targetKode}")
	KeywordUtil.markPassed("📊 Total data: ${totalData}")
	KeywordUtil.markPassed("➡ Baris Excel: ${foundRowExcel}, Nomor urut: ${nomorUrut}")
	
	KeywordUtil.markPassed("Verifikasi Excel selesai")
}

workbook.close()

WebUI.closeBrowser()

