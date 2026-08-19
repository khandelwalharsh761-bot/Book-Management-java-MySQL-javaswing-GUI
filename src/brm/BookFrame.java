package brm;
import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.awt.event.*;
import java.awt.*;
public class BookFrame {
    Connection con;
    PreparedStatement ps;
    JFrame frame=new JFrame("Book Management");
    JTabbedPane tabbedPane=new JTabbedPane();
    JPanel insertPanel,viewPanel;
    JLabel l1,l2,l3,l4,l5;
    JTextField t1,t2,t3,t4,t5;
    JButton saveButton,updateButton,deleteButton;
    JScrollPane scrollPane;
    JTable table;
    DefaultTableModel tm;
    String []colNames={"book Id","title","publisher","author","price"};
    public BookFrame(){
        getConnectionFromMySql();
        initComponents();
    }
    public void initComponents(){
        //components for insert form
        l1=new JLabel("Book ID");
        l2=new JLabel("Title");
        l3=new JLabel("Publisher");
        l4=new JLabel("Author");
        l5=new JLabel("Price");
        t1=new JTextField();
        t2=new JTextField();
        t3=new JTextField();
        t4=new JTextField();
        t5=new JTextField();
        saveButton=new JButton("Save");
        l1.setBounds(100,100,100,20);
        l2.setBounds(100,150,100,20);
        l3.setBounds(100,200,100,20);
        l4.setBounds(100,250,100,20);
        l5.setBounds(100,300,100,20);
        t1.setBounds(250,100,100,20);
        t2.setBounds(250,150,100,20);
        t3.setBounds(250,200,100,20);
        t4.setBounds(250,250,100,20);
        t5.setBounds(250,300,100,20);
        saveButton.setBounds(100,350,100,30);
        saveButton.addActionListener(new InsertBookRecord());
        insertPanel=new JPanel();
        insertPanel.setLayout(null);
        insertPanel.add(l1);
        insertPanel.add(l2);
        insertPanel.add(l3);
        insertPanel.add(l4);
        insertPanel.add(l5);
        insertPanel.add(t1);
        insertPanel.add(t2);
        insertPanel.add(t3);
        insertPanel.add(t4);
        insertPanel.add(t5);
        insertPanel.add(saveButton);

        //components for view
        ArrayList<Book> bookList=fetchBookRecords();
        setDataOnTable(bookList);

        updateButton=new JButton("Update Book");
        updateButton.addActionListener(new UpdateBookRecords());

        deleteButton=new JButton("Delete Book");
        deleteButton.addActionListener(new DeleteBookRecords());
        viewPanel=new JPanel();
        viewPanel.add(updateButton);
        viewPanel.add(deleteButton);
        scrollPane=new JScrollPane(table);
        viewPanel.add(scrollPane);

        tabbedPane.add(viewPanel);
        tabbedPane.add(insertPanel);
        tabbedPane.addChangeListener(new TabChangeHandler());

        frame.add(tabbedPane);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500,500);
        frame.setVisible(true);
    }
    public void updateTable(ArrayList<Book> bookList){
        Object [][]obj=new Object[bookList.size()][5];
        for(int i=0;i<bookList.size();i++){
            obj[i][0]=bookList.get(i).getBookId();
            obj[i][1]=bookList.get(i).getTitle();
            obj[i][2]=bookList.get(i).getAuthor();
            obj[i][3]=bookList.get(i).getPublisher();
            obj[i][4]=bookList.get(i).getPrice();

        }
        tm.setRowCount(bookList.size());
        for(int i=0;i< bookList.size();i++){
            tm.setValueAt(obj[i][0],i,0);
            tm.setValueAt(obj[i][1],i,1);
            tm.setValueAt(obj[i][2],i,2);
            tm.setValueAt(obj[i][3],i,3);
            tm.setValueAt(obj[i][4],i,4);
        }
        table.setModel(tm);
    }
    public void setDataOnTable(ArrayList<Book> bookList){
        Object [][]obj=new Object[bookList.size()][5];
        for(int i=0;i<bookList.size();i++){
            obj[i][0]=bookList.get(i).getBookId();
            obj[i][1]=bookList.get(i).getTitle();
            obj[i][2]=bookList.get(i).getAuthor();
            obj[i][3]=bookList.get(i).getPublisher();
            obj[i][4]=bookList.get(i).getPrice();

        }
        table=new JTable();
        tm=new DefaultTableModel();
        tm.setColumnCount(5);
        tm.setRowCount(bookList.size());
        tm.setColumnIdentifiers(colNames);
        for(int i=0;i< bookList.size();i++){
            tm.setValueAt(obj[i][0],i,0);
            tm.setValueAt(obj[i][1],i,1);
            tm.setValueAt(obj[i][2],i,2);
            tm.setValueAt(obj[i][3],i,3);
            tm.setValueAt(obj[i][4],i,4);
        }
        table.setModel(tm);
    }
    public ArrayList<Book> fetchBookRecords(){
        ArrayList<Book> bookList = new ArrayList<Book>();
        String q = "Select * from book";
        try {
            ps = con.prepareStatement(q);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Book b = new Book();
                b.setBookId(rs.getInt(1));
                b.setTitle(rs.getString(2));
                b.setAuthor(rs.getString(3));
                b.setPublisher(rs.getString(4));
                b.setPrice(rs.getDouble(5));
                bookList.add(b);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        finally{
            return bookList;
        }
    }
    public void getConnectionFromMySql(){
        String url="jdbc:mysql://localhost:3306";
        String userName="root";
        String password="Heenu@7221";
        try{
            con=DriverManager.getConnection(url,userName,password);
            System.out.println("Connection established");
            Statement s=con.createStatement();
            s.executeUpdate("Create database if not exists db4 ");
            s.execute("use db4");
            String q="Create table if not exists book(bookId int primary key,title varchar(255),author varchar(255),publisher varchar(255),price double(7,2))";
            s.execute(q);
        }catch (SQLException e){
            System.out.println("Exception: "+e.getMessage());
        }
    }
    class InsertBookRecord implements ActionListener{
        public void actionPerformed(ActionEvent e){
            Book b1=readFromData();
            String q="insert into book(bookId,title,author,publisher,price) values(?,?,?,?,?)";
            try{
                ps=con.prepareStatement(q);
                ps.setInt(1,b1.getBookId());
                ps.setString(2,b1.getTitle());
                ps.setString(3,b1.getAuthor());
                ps.setString(4,b1.getPublisher());
                ps.setDouble(5,b1.getPrice());
                ps.execute();
                t1.setText("");
                t2.setText("");
                t3.setText("");
                t4.setText("");
                t5.setText("");
            } catch (SQLException ex) {
                System.out.println("Exception: "+ex.getMessage());
                JOptionPane.showMessageDialog(frame," Error: Duplicate book id");
                t1.setText("");
            }
        }
        Book readFromData(){
            Book b1=new Book();
            b1.setBookId(Integer.parseInt(t1.getText()));
            b1.setTitle(t2.getText());
            b1.setAuthor(t3.getText());
            b1.setPublisher(t4.getText());
            b1.setPrice(Double.parseDouble(t5.getText()));
            return b1;
        }
    }
    class TabChangeHandler implements ChangeListener{
        public void stateChanged(ChangeEvent e){
            int index=tabbedPane.getSelectedIndex();
            if(index==0){
                ArrayList<Book> bookList=fetchBookRecords();
                updateTable(bookList);
            }
            if(index==1){

            }
        }
    }
    class UpdateBookRecords implements ActionListener{
        public void actionPerformed(ActionEvent e){
            if(table.isEditing()){
                table.getCellEditor().stopCellEditing();
            }
            ArrayList<Book> updatedBookList=readTableData();
            String q="update book set title=?,price=?,author=?,publisher=? where bookId=?";
            try{
                ps=con.prepareStatement(q);
                for(int i=0;i< updatedBookList.size();i++){
                    ps.setString(1,updatedBookList.get(i).getTitle());
                    ps.setDouble(2,updatedBookList.get(i).getPrice());
                    ps.setString(3,updatedBookList.get(i).getAuthor());
                    ps.setString(4,updatedBookList.get(i).getPublisher());
                    ps.setInt(5,updatedBookList.get(i).getBookId());
                    ps.executeUpdate();
                }
            }catch(SQLException ex){
                System.out.println("Exception: "+ex.getMessage());
            }
            finally{
                // Refresh the table with fresh data from the database
                ArrayList<Book> bookList=fetchBookRecords();
                updateTable(bookList);
            }
        }
        ArrayList<Book> readTableData(){
            ArrayList<Book> updatedBookList=new ArrayList<Book>();
            for(int i=0;i<table.getRowCount();i++){
                try{
                    Book b=new Book();
                    b.setBookId(Integer.parseInt(table.getValueAt(i,0).toString()));
                    b.setTitle(table.getValueAt(i,1).toString());
                    b.setPrice(Double.parseDouble(table.getValueAt(i,4).toString()));
                    b.setAuthor(table.getValueAt(i,2).toString());
                    b.setPublisher(table.getValueAt(i,3).toString());
                    updatedBookList.add(b);
                }catch(NumberFormatException ex){
                    JOptionPane.showMessageDialog(frame,"Row "+(i+1)+" has an invalid Book ID or Price. Please check it.");
                }
            }
            return updatedBookList;
        }
    }
    class DeleteBookRecords implements ActionListener{
        public void actionPerformed(ActionEvent e){
            int rowNo=table.getSelectedRow();
            if(rowNo!=-1){
                int id=(int)table.getValueAt(rowNo,0);
                String q="delete from book where bookId=?";
                try{
                    ps=con.prepareStatement(q);
                    ps.setInt(1,id);
                    ps.execute();
                } catch (SQLException ex) {
                    System.out.println("Exception: "+ex.getMessage());
                }
                finally {
                    ArrayList<Book> bookList=fetchBookRecords();
                    updateTable(bookList);
                }
            }
        }
    }
}
