"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring works correctly and validates
one small core rule from the game logic.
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
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement_and_firing():
    """Test basic tank movement and firing functionality."""
    tank = Tank(position=(10, 20), direction=45.0)
    
    # Test movement (should not raise exception)
    tank.move()
    
    # Test firing
    projectile_position = tank.fire()
    assert projectile_position == (10, 20)


def test_projectile_movement_and_interaction():
    """Test basic projectile movement and interaction."""
    projectile = Projectile(position=(5, 5), velocity=(1, 1))
    
    # Test movement (should not raise exception)
    projectile.move()
    
    # Test interaction (should not raise exception)
    projectile.interact()


def test_collision_detection():
    """Test collision detection returns expected type."""
    collision = Collision()
    
    # Test collision detection (should return None or list of tuples)
    result = collision.detect()
    assert result is None or isinstance(result, list)


def test_game_state_management():
    """Test basic game state management functionality."""
    state = State()
    
    # Test initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["health"] == 100
    assert initial_state["level"] == 1
    assert initial_state["game_over"] is False
    assert initial_state["winner"] is None
    
    # Test state update
    state.update()
    
    # Test state after update
    updated_state = state.get_state()
    assert updated_state["score"] == 0  # No changes in this simple implementation
    assert updated_state["health"] == 100
    assert updated_state["level"] == 1
    assert updated_state["game_over"] is False
    assert updated_state["winner"] is None
    
    # Test state reset
    state.reset()
    reset_state = state.get_state()
    assert reset_state["score"] == 0
    assert reset_state["health"] == 100
    assert reset_state["level"] == 1
    assert reset_state["game_over"] is False
    assert reset_state["winner"] is None


def test_game_run_method():
    """Test that the game run method executes without errors."""
    game = Game()
    
    # This should not raise any exceptions
    game.run()


def test_protocol_compliance():
    """Test that all required modules are imported and accessible."""
    # Import all the modules that should be available
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Verify we can instantiate each class
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify all instances are created
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)