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


def test_tank_initialization():
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized with default values."""
    state = State()
    assert state is not None
    assert isinstance(state, State)


def test_game_components_existence():
    """Test that Game has all required components."""
    game = Game()
    
    # Check that all expected components are present
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Check that components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_methods_exist():
    """Test that Tank has required methods."""
    tank = Tank()
    
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'move'))
    assert callable(getattr(tank, 'fire'))


def test_projectile_methods_exist():
    """Test that Projectile has required methods."""
    projectile = Projectile()
    
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'move'))
    assert callable(getattr(projectile, 'interact'))


def test_collision_methods_exist():
    """Test that Collision has required methods."""
    collision = Collision()
    
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))


def test_state_methods_exist():
    """Test that State has required methods."""
    state = State()
    
    assert hasattr(state, 'update')
    assert hasattr(state, 'get_state')
    assert hasattr(state, 'set_state')
    assert callable(getattr(state, 'update'))
    assert callable(getattr(state, 'get_state'))
    assert callable(getattr(state, 'set_state'))


def test_collision_detection_returns_boolean():
    """Test that collision detection returns a boolean value."""
    collision = Collision()
    result = collision.detect()
    assert isinstance(result, bool)


def test_state_update_changes_round_number():
    """Test that state update increments the round number."""
    state = State()
    initial_round = state.get_state()["round_number"]
    
    # Call update to change state
    state.update()
    
    updated_round = state.get_state()["round_number"]
    assert updated_round == initial_round + 1


def test_state_get_and_set_state():
    """Test that state can be retrieved and set properly."""
    state = State()
    
    # Get initial state
    initial_state = state.get_state()
    
    # Modify state data
    modified_data = {"score": 100, "health": 50, "round_number": 5}
    
    # Set new state
    state.set_state(modified_data)
    
    # Verify state was updated
    updated_state = state.get_state()
    assert updated_state["score"] == 100
    assert updated_state["health"] == 50
    assert updated_state["round_number"] == 5
    
    # Verify original state is unchanged
    assert initial_state["score"] == 0
    assert initial_state["health"] == 100
    assert initial_state["round_number"] == 1


def test_runtime_wiring():
    """Test basic runtime wiring by creating and running game components."""
    # This test ensures all components can be imported and instantiated
    # as expected in the runtime environment
    
    # Create all components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    game = Game()
    
    # Verify all components are created successfully
    assert tank is not None
    assert projectile is not None
    assert collision is not None
    assert state is not None
    assert game is not None
    
    # Verify that game contains all expected components
    assert game._tank is not None
    assert game._projectile is not None
    assert game._collision is not None
    assert game._state is not None
    
    # Verify that run method exists and is callable
    assert callable(game.run)
    
    # Verify that components have their respective methods
    assert callable(tank.move)
    assert callable(tank.fire)
    assert callable(projectile.move)
    assert callable(projectile.interact)
    assert callable(collision.detect)
    assert callable(state.update)
    assert callable(state.get_state)
    assert callable(state.set_state)