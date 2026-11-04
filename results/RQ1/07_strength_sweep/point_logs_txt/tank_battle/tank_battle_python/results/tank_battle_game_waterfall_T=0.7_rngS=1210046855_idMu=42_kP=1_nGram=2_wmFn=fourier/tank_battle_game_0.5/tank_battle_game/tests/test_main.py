"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It verifies that all required modules can be imported and that the main game
components interact as expected.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_module_imports():
    """Test that all required modules can be imported successfully."""
    # These imports are already tested by the test runner setup,
    # but we include them here to ensure they're accessible
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    game = Game()
    assert game is not None
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')


def test_tank_initialization():
    """Test that the Tank class can be initialized with default and custom parameters."""
    # Test default initialization
    tank = Tank()
    assert tank is not None
    assert tank.position == (0.0, 0.0)
    assert tank.health == 100
    
    # Test custom initialization
    tank_custom = Tank(position=(10.0, 20.0))
    assert tank_custom.position == (10.0, 20.0)
    assert tank_custom.health == 100


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default and custom parameters."""
    # Test default initialization
    projectile = Projectile()
    assert projectile is not None
    assert projectile.position == (0.0, 0.0)
    assert projectile.velocity == (0.0, 0.0)
    assert projectile.active is True
    
    # Test custom initialization
    projectile_custom = Projectile(
        position=(5.0, 15.0),
        velocity=(2.0, 3.0)
    )
    assert projectile_custom.position == (5.0, 15.0)
    assert projectile_custom.velocity == (2.0, 3.0)
    assert projectile_custom.active is True


def test_collision_detection():
    """Test that the Collision class can be initialized and perform basic operations."""
    collision = Collision()
    assert collision is not None
    assert hasattr(collision, '_collisions')
    
    # Create test tank and projectile
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(5.0, 5.0))
    
    # Test collision detection with no actual collision
    result = collision.detect(tank, [projectile])
    assert isinstance(result, list)
    assert len(result) == 0
    
    # Test collision detection with actual collision (within radius)
    # Move projectile closer to tank
    projectile = Projectile(position=(9.0, 9.0))
    result = collision.detect(tank, [projectile])
    assert len(result) == 1
    assert result[0][0] is tank
    assert result[0][1] is projectile


def test_state_management():
    """Test that the State class can be initialized and manages state correctly."""
    state = State()
    assert state is not None
    assert hasattr(state, '_game_state')
    
    # Check initial state values
    assert state.game_state["score"] == 0
    assert state.game_state["round"] == 1
    assert state.game_state["game_over"] is False
    assert state.game_state["winner"] is None
    
    # Test score manipulation
    state.set_score(100)
    assert state.get_score() == 100
    
    # Test game over status
    state.set_game_over(True)
    assert state.is_game_over() is True
    
    # Test winner manipulation
    state.set_winner("Player1")
    assert state.get_winner() == "Player1"
    
    # Test state update functionality
    initial_round = state.game_state["round"]
    state.update()
    assert state.game_state["round"] == initial_round + 1


def test_game_run_method():
    """Test that the Game.run() method executes without raising exceptions."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_runtime_wiring():
    """Test that all components are properly wired together in the Game class."""
    game = Game()
    
    # Verify all components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    
    # Verify that components have expected methods
    assert callable(getattr(game._tank, 'move', None))
    assert callable(getattr(game._tank, 'fire', None))
    assert callable(getattr(game._projectile, 'move', None))
    assert callable(getattr(game._projectile, 'interact', None))
    assert callable(getattr(game._collision, 'detect', None))
    assert callable(getattr(game._state, 'update', None))