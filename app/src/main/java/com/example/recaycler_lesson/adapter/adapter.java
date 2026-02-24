package com.example.recaycler_lesson.adapter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.recaycler_lesson.R;
import com.example.recaycler_lesson.model.Product;
import java.util.List;
import de.hdodenhof.circleimageview.CircleImageView;
public class adapter extends RecyclerView.Adapter<adapter.ProductViewHolder> {
    public adapter(List<Product> productList) {
        this.productList = productList;
    }
    List<Product>productList;
    @NonNull
    @Override
    public adapter.ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adapter,parent,false);
        return new ProductViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull adapter.ProductViewHolder holder, int position) {
        Product product=productList.get(position);
        holder.imageView.setImageResource(product.getImageId());
        holder.tvtitle.setText(product.getTittle());
        holder.tvsubtitle.setText(product.getSubtitle());
    }
    @Override
    public int getItemCount() {
        return productList.size();
    }
    public class ProductViewHolder extends RecyclerView.ViewHolder {
        CircleImageView imageView;
        TextView tvtitle,tvsubtitle;
        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }
}

