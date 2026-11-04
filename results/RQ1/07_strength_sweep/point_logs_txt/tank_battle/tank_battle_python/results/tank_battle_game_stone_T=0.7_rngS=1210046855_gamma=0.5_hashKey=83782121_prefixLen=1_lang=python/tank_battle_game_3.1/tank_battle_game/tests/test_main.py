"""
Protocol test for the tank battle game.

This file contains automated tests that verify the basic runtime wiring
and one small core rule of the tank battle game.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are properly initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_executes_core_components():
    """Test that the game run method executes core component methods."""
    game = Game()
    
    # Mock the component methods to track if they are called
    original_tank_move = game._tank.move
    original_tank_fire = game._tank.fire
    original_projectile_move = game._projectile.move
    original_projectile_interact = game._projectile.interact
    original_collision_detect = game._collision.detect
    original_state_update = game._state.update
    
    # Track if methods were called
    tank_move_called = []
    tank_fire_called = []
    projectile_move_called = []
    projectile_interact_called = []
    collision_detect_called = []
    state_update_called = []
    
    # Replace methods with tracking versions
    def track_tank_move(*args, **kwargs):
        tank_move_called.append(True)
        return original_tank_move(*args, **kwargs)
    
    def track_tank_fire(*args, **kwargs):
        tank_fire_called.append(True)
        return original_tank_fire(*args, **kwargs)
    
    def track_projectile_move(*args, **kwargs):
        projectile_move_called.append(True)
        return original_projectile_move(*args, **kwargs)
    
    def track_projectile_interact(*args, **kwargs):
        projectile_interact_called.append(True)
        return original_projectile_interact(*args, **kwargs)
    
    def track_collision_detect(*args, **kwargs):
        collision_detect_called.append(True)
        return original_collision_detect(*args, **kwargs)
    
    def track_state_update(*args, **kwargs):
        state_update_called.append(True)
        return original_state_update(*args, **kwargs)
    
    # Apply tracking wrappers
    game._tank.move = track_tank_move
    game._tank.fire = track_tank_fire
    game._projectile.move = track_projectile_move
    game._projectile.interact = track_projectile_interact
    game._collision.detect = track_collision_detect
    game._state.update = track_state_update
    
    # Run the game
    game.run()
    
    # Verify that all core methods were called
    assert len(tank_move_called) == 1
    assert len(tank_fire_called) == 1
    assert len(projectile_move_called) == 1
    assert len(projectile_interact_called) == 1
    assert len(collision_detect_called) == 1
    assert len(state_update_called) == 1


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Create a tank at position (0, 0)
    tank = Tank(position=(0.0, 0.0))
    
    # Create a projectile at position (0.5, 0.5)
    projectile = Projectile(position=(0.5, 0.5))
    
    # Create collision detector
    collision = Collision()
    
    # Check for collision with default tolerance
    result = collision.detect(tank, projectile)
    
    # With tolerance=1.0, distance sqrt(0.5^2 + 0.5^2) = sqrt(0.5) ≈ 0.707 < 1.0
    # So collision should be detected
    assert result is True


def test_collision_detection_no_collision():
    """Test collision detection when objects are far apart."""
    # Create a tank at position (0, 0)
    tank = Tank(position=(0.0, 0.0))
    
    # Create a projectile at position (2.0, 2.0)
    projectile = Projectile(position=(2.0, 2.0))
    
    # Create collision detector
    collision = Collision()
    
    # Check for collision with default tolerance
    result = collision.detect(tank, projectile)
    
    # Distance sqrt(2^2 + 2^2) = sqrt(8) ≈ 2.83 > 1.0
    # So no collision should be detected
    assert result is False


def test_game_state_update():
    """Test that game state updates correctly."""
    state = State()
    
    # Get initial state
    initial_state = state.get_state()
    
    # Verify initial state values
    assert initial_state["score"] == 0
    assert initial_state["round_number"] == 1
    assert initial_state["game_over"] is False
    assert initial_state["winner"] is None
    
    # Update state with different events
    state.update("tank_hit", tank_id=1)
    state.update("projectile_destroyed")
    state.update("round_end")
    
    # Get updated state
    updated_state = state.get_state()
    
    # Verify changes
    assert updated_state["score"] == 15  # 10 for tank_hit + 5 for projectile_destroyed
    assert updated_state["round_number"] == 2
    assert updated_state["game_over"] is False
    assert updated_state["winner"] is None
    
    # Test game over event
    state.update("game_over", winner="Player 1")
    
    # Get final state
    final_state = state.get_state()
    
    # Verify game over changes
    assert final_state["game_over"] is True
    assert final_state["winner"] == "Player 1"