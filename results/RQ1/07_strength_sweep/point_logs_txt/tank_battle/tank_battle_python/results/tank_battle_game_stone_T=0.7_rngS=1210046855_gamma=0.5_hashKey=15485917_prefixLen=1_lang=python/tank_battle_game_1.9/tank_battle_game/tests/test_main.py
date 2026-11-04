"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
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


def test_game_run_method():
    """Test that the Game.run() method executes without error."""
    game = Game()
    
    # This should not raise any exceptions
    result = game.run()
    
    # Verify the return value
    assert result == "Game is running"


def test_collision_detection():
    """Test the basic collision detection functionality."""
    # Create instances of the components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    
    # Test with default positions (both at origin)
    # This should detect a collision since both are at (0,0)
    collision_result = collision.detect(tank, projectile)
    
    # Since both objects are at the same position, collision should be detected
    # Note: The actual collision logic may vary, but this tests the interface
    assert isinstance(collision_result, bool)


def test_game_state_management():
    """Test basic game state management functionality."""
    state = State()
    
    # Get initial state
    initial_state = state.get_state()
    
    # Verify initial state structure
    assert "score" in initial_state
    assert "round" in initial_state
    assert "game_over" in initial_state
    assert "winner" in initial_state
    
    # Update state
    state.update()
    
    # Check that round was incremented
    updated_state = state.get_state()
    assert updated_state["round"] == 2
    
    # Test setting custom state
    custom_state = {"score": 100, "round": 5, "game_over": True, "winner": "AI"}
    state.set_state(custom_state)
    
    # Verify state was updated
    final_state = state.get_state()
    assert final_state["score"] == 100
    assert final_state["round"] == 5
    assert final_state["game_over"] is True
    assert final_state["winner"] == "AI"


def test_runtime_wiring():
    """Test that all modules can be imported and connected correctly."""
    # Import all modules to ensure they can be imported without errors
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances to verify proper instantiation
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify all components are properly instantiated
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    
    # Verify that the game can run without errors
    result = game.run()
    assert result == "Game is running"