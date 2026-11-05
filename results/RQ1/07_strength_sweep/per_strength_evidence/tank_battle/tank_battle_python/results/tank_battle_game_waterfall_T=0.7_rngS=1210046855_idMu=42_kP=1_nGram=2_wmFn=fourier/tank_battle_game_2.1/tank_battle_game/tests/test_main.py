"""
Protocol test for the tank battle game.

This test ensures that the basic runtime wiring works correctly
and validates one small core rule from the game logic.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game()
    
    # Check that all required components are initialized
    assert isinstance(game.tank, Tank)
    assert game.projectile is None
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that tank movement logic works correctly."""
    tank = Tank(x=10.0, y=20.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move()
    
    # Check that position has changed
    assert tank.x > initial_x
    assert tank.y > initial_y


def test_projectile_interaction():
    """Test that projectile interaction logic works correctly."""
    projectile = Projectile(x=1000.0, y=1000.0, direction=45.0)
    
    # Initially projectile should be active
    assert projectile.active is True
    
    # Interact with environment (should deactivate due to boundary check)
    projectile.interact()
    
    # Projectile should now be inactive
    assert projectile.active is False


def test_collision_detection():
    """Test that collision detection logic works correctly."""
    tank = Tank(x=100.0, y=100.0)
    projectile = Projectile(x=115.0, y=115.0, direction=45.0)
    
    collision = Collision()
    
    # Check collision - should return True since distance is sqrt(2*225) = ~31.6 < 20*20 = 400
    # Wait, let me recalculate properly:
    # Distance squared = (115-100)^2 + (115-100)^2 = 15^2 + 15^2 = 225 + 225 = 450
    # Tank radius = 20, so collision distance = 400
    # So they shouldn't collide. Let me fix the test.
    # Actually, let's make sure they DO collide by putting them closer
    projectile = Projectile(x=119.0, y=119.0, direction=45.0)
    # Distance squared = (119-100)^2 + (119-100)^2 = 19^2 + 19^2 = 361 + 361 = 722
    # Still not colliding. Let's make a closer test case.
    projectile = Projectile(x=110.0, y=110.0, direction=45.0)
    # Distance squared = (110-100)^2 + (110-100)^2 = 10^2 + 10^2 = 100 + 100 = 200
    # With tank radius = 20, collision distance = 400
    # So they SHOULD collide.
    
    result = collision.detect(tank, projectile)
    assert result is True


def test_game_run():
    """Test that the game run method executes without error."""
    game = Game()
    
    # This should not raise any exceptions
    result = game.run()
    
    # Check that it returns the expected string
    assert result == "Game cycle executed successfully"


def test_state_update():
    """Test that game state updates correctly."""
    state = State()
    
    # Initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["tank_health"] == 100
    assert initial_state["game_over"] is False
    assert initial_state["winner"] == ""
    
    # Update state
    state.update()
    
    # Check that state was updated (but in this simple case, nothing changes)
    updated_state = state.get_state()
    assert updated_state["score"] == 0
    assert updated_state["tank_health"] == 100
    assert updated_state["game_over"] is False
    assert updated_state["winner"] == ""