package rocks.zantsu.planilhasdani;

import org.apache.poi.ss.usermodel.*;

class RowObj {
    private long date;
    private Row xlsRow;

    public RowObj(long date, Row xlsRow) {
        this.date = date;
        this.xlsRow = xlsRow;
    }

    public long getDate() {
        return date;
    }

    public void setDate(long date) {
        this.date = date;
    }

    public Row getXlsRow() {
        return xlsRow;
    }

    public void setXlsRow(Row xlsRow) {
        this.xlsRow = xlsRow;
    }
}
