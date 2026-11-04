"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    game = Game()
    assert game is not None
    assert isinstance(game, Game)


def test_game_components_exist():
    """Test that all required components are properly initialized in the Game class."""
    game = Game()
    
    # Check that all required components are present
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Check that components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank class can perform movement without errors."""
    tank = Tank()
    tank.move()
    # Since move() is a placeholder, we just verify it doesn't raise an exception


def test_tank_firing():
    """Test that the Tank class can fire a projectile."""
    tank = Tank()
    result = tank.fire()
    assert result is True


def test_projectile_movement():
    """Test that the Projectile class can move without errors."""
    projectile = Projectile()
    projectile.move()
    # Since move() is a placeholder, we just verify it doesn't raise an exception


def test_projectile_interaction():
    """Test that the Projectile class can interact with environment."""
    projectile = Projectile()
    result = projectile.interact()
    assert result is True


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    result = collision.detect()
    assert result is False


def test_state_update():
    """Test that the State class can update game state."""
    state = State()
    state.update()
    # Verify that state is updated correctly
    current_state = state.get_state()
    assert current_state["score"] == 1
    assert current_state["health"] == 100
    assert current_state["level"] == 1
    assert current_state["game_over"] is False
    assert current_state["winner"] is None


def test_state_validation():
    """Test that the State class properly validates its state."""
    state = State()
    
    # Test health validation
    state.set_state({"health": -10})
    validated_state = state.get_state()
    assert validated_state["health"] == 0
    
    state.set_state({"health": 150})
    validated_state = state.get_state()
    assert validated_state["health"] == 100
    
    # Test score validation
    state.set_state({"score": -50})
    validated_state = state.get_state()
    assert validated_state["score"] == 0
    
    # Test level validation
    state.set_state({"level": 0})
    validated_state = state.get_state()
    assert validated_state["level"] == 1


def test_state_reset():
    """Test that the State class can reset to initial state."""
    state = State()
    
    # Modify the state
    state.set_state({"score": 100, "health": 50, "game_over": True})
    
    # Reset the state
    state.reset()
    
    # Verify reset
    reset_state = state.get_state()
    assert reset_state["score"] == 0
    assert reset_state["health"] == 100
    assert reset_state["level"] == 1
    assert reset_state["game_over"] is False
    assert reset_state["winner"] is None


def test_game_run_method():
    """Test that the Game class run method executes without errors."""
    game = Game()
    # This should not raise any exceptions
    game.run()


def test_protocol_compliance():
    """Test that the core modules work together as expected."""
    # Create all components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    game = Game()
    
    # Verify all components can be created
    assert tank is not None
    assert projectile is not None
    assert collision is not None
    assert state is not None
    assert game is not None
    
    # Verify they have the expected methods
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    assert hasattr(collision, 'detect')
    assert hasattr(state, 'update')
    assert hasattr(state, 'get_state')
    assert hasattr(state, 'set_state')
    assert hasattr(state, 'reset')
    assert hasattr(game, 'run')
    
    # Verify the game can run
    game.run()
    
    # Verify state updates
    initial_score = state.get_state()["score"]
    state.update()
    updated_score = state.get_state()["score"]
    assert updated_score == initial_score + 1