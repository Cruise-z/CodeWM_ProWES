"""
Protocol test for the tank battle game.

This module contains automated tests that verify the basic runtime wiring
and one small core rule of the tank battle game.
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
    """Test that the Tank class can be initialized with default and custom positions."""
    # Test default initialization
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)
    
    # Test custom initialization
    tank_custom = Tank(position=(10.0, 20.0))
    assert tank_custom is not None
    assert isinstance(tank_custom, Tank)


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default and custom properties."""
    # Test default initialization
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Test custom initialization
    projectile_custom = Projectile(
        position=(5.0, 15.0),
        velocity=(2.0, 3.0)
    )
    assert projectile_custom is not None
    assert isinstance(projectile_custom, Projectile)


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized and has correct default values."""
    state = State()
    assert state is not None
    assert isinstance(state, State)
    
    # Verify initial state values
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["health"] == 100
    assert initial_state["round"] == 1
    assert initial_state["game_over"] is False


def test_game_components_exist():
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


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Test collision detection when projectile is close to tank
    tank_pos = (0.0, 0.0)
    proj_pos = (0.5, 0.0)  # Within collision threshold
    result = collision.detect(tank_pos, proj_pos)
    assert result is True
    
    # Test no collision when projectile is far from tank
    proj_pos_far = (2.0, 0.0)  # Beyond collision threshold
    result = collision.detect(tank_pos, proj_pos_far)
    assert result is False


def test_state_update_functionality():
    """Test that state updates correctly."""
    state = State()
    
    # Get initial state
    initial_state = state.get_state()
    
    # Update state
    state.update()
    
    # Check that round incremented
    updated_state = state.get_state()
    assert updated_state["round"] == initial_state["round"] + 1
    
    # Check that health decreased
    assert updated_state["health"] == initial_state["health"] - 1
    
    # Check that game is not over yet
    assert updated_state["game_over"] is False


def test_game_run_method_exists():
    """Test that Game has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_runtime_wiring():
    """Test basic runtime wiring by ensuring all modules can be imported and used together."""
    # Import all modules
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify they are all created successfully
    assert game is not None
    assert tank is not None
    assert projectile is not None
    assert collision is not None
    assert state is not None
    
    # Verify they are of correct types
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)