package com.gabriel.drawfx.model;

import com.gabriel.drawfx.service.RendererService;
import lombok.Data;

import java.awt.*;
@Data
public abstract class Shape {
    int id;
    private Point location;
    private Point end;
    private Color color;
    private Color fill;
    private RendererService rendererService;

    public Shape(Point location){
        this.setLocation(location);
        this.setEnd(location);
    }

    public void setEnd(Point end) {
        this.end = end;
    }

    public Point getEnd(){
        return end;
    }

    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id=id;
    }
    public void setLocation(Point location) {
        this.location=location;
    }

    public Point getLocation(){
        return location;
    }
    public void setColor(Color color){
        this.color=color;
    }
    public Color getColor(){
        return color;
    }

    public void setRendererService(RendererService rendererService){
        this.rendererService=rendererService;
    }
    public RendererService getRendererService(){
        return rendererService;

    }}
