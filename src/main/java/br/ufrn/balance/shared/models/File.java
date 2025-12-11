package br.ufrn.balance.shared.models;

import br.ufrn.balance.shared.FileStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class File {
    String name;
    String header;
    List<Payment> body;
    String trailer;
    FileStatus status;
    String currentPaymentId;
    Balance currentBalance;

    @Override
    public String toString() {
        return "File{" +
                "name='" + name + '\'' +
                ", header='" + header + '\'' +
                ", body=" + body.toString() +
                ", trailer='" + trailer + '\'' +
                ", status=" + status +
                ", currentPaymentId='" + currentPaymentId + '\'' +
                '}';
    }
}
