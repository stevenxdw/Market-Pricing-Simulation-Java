/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package marketchannel;

import java.util.ArrayList;

/**
 *
 * @author jiaenxu
 */

public class ChannelDirectory {
    private ArrayList<Channel> channels;

    public ChannelDirectory() { this.channels = new ArrayList<>(); }

    public void addChannel(Channel c) { channels.add(c); }
    public ArrayList<Channel> getChannels() { return channels; }

    public Channel findById(String id) {
        for (Channel c : channels) if (c.getId().equals(id)) return c;
        return null;
    }
}

