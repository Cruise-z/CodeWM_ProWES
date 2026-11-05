"""
Protocol test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Verify that all required components are present
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can move."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move(distance=1.0)
    
    # Verify position changed
    assert tank.x > initial_x
    assert tank.y > initial_y


def test_tank_firing():
    """Test that the Tank class can fire."""
    tank = Tank()
    
    # Fire the tank and verify result
    result = tank.fire()
    assert result is True


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move(distance=1.0)
    
    # Verify position changed
    assert projectile.x > initial_x
    assert projectile.y > initial_y


def test_projectile_interaction():
    """Test that the Projectile class can interact."""
    projectile = Projectile()
    
    # Interact with environment and verify result
    result = projectile.interact()
    assert result is True


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    
    # Test collision detection with overlapping objects
    tank_pos = (0.0, 0.0)
    proj_pos = (0.1, 0.1)
    
    result = collision.detect(tank_pos, proj_pos)
    assert result is True
    
    # Test collision detection with non-overlapping objects
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 2.0)
    
    result = collision.detect(tank_pos, proj_pos)
    assert result is False


def test_game_state_update():
    """Test that the State class can update game state."""
    state = State()
    
    # Initial state check
    initial_state = state.get_state()
    assert initial_state["game_running"] is True
    assert initial_state["score"] == 0
    assert initial_state["round_number"] == 1
    assert initial_state["player_lives"] == 3
    assert initial_state["game_over"] is False
    assert initial_state["winner"] is None
    
    # Update state with collision
    state.update(collision_detected=True)
    updated_state = state.get_state()
    assert updated_state["score"] == 10
    
    # Update state with projectile fired
    state.update(projectile_fired=True)
    updated_state = state.get_state()
    assert updated_state["round_number"] == 2
    
    # Update state with tank destroyed
    state.update(tank_destroyed=True)
    updated_state = state.get_state()
    assert updated_state["player_lives"] == 2
    assert updated_state["game_over"] is False


def test_runtime_wiring():
    """Test basic runtime wiring by creating and running a simple game instance."""
    # This test ensures that all modules can be imported and connected correctly
    game = Game()
    
    # Verify that we can access all components without errors
    assert game.tank is not None
    assert game.projectile is not None
    assert game.collision is not None
    assert game.state is not None
    
    # Verify that we can call methods on components
    assert callable(game.tank.move)
    assert callable(game.tank.fire)
    assert callable(game.projectile.move)
    assert callable(game.projectile.interact)
    assert callable(game.collision.detect)
    assert callable(game.state.update)