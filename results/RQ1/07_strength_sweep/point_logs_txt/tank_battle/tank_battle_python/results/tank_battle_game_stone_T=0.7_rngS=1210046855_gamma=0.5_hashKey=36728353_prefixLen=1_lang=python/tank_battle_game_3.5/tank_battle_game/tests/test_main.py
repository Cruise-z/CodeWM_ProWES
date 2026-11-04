"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as required by the protocol.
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


def test_tank_initialization():
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    assert tank is not None
    assert tank._position == (0.0, 0.0)
    assert tank._direction == 0.0


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert projectile._position == (0.0, 0.0)
    assert projectile._direction == 0.0
    assert projectile._speed == 5.0


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None


def test_state_initialization():
    """Test that the State class can be initialized with default values."""
    state = State()
    assert state is not None
    assert state._game_data['score'] == 0
    assert state._game_data['health'] == 100
    assert state._game_data['level'] == 1
    assert state._game_data['game_over'] is False


def test_game_components_exist():
    """Test that all required components are properly set in the Game class."""
    game = Game()
    
    # Verify that all expected components are present
    assert hasattr(game, '_tank')
    assert isinstance(game._tank, Tank)
    
    assert hasattr(game, '_projectile')
    assert isinstance(game._projectile, Projectile)
    
    assert hasattr(game, '_collision')
    assert isinstance(game._collision, Collision)
    
    assert hasattr(game, '_state')
    assert isinstance(game._state, State)


def test_core_rule_collision_detection():
    """Test the core rule of collision detection returns a boolean value."""
    collision = Collision()
    
    # Test that the detect method returns a boolean
    result = collision.detect()
    assert isinstance(result, bool)


def test_core_rule_state_update():
    """Test the core rule of game state update modifies game data."""
    state = State()
    
    # Store original values
    original_score = state._game_data['score']
    original_health = state._game_data['health']
    original_game_over = state._game_data['game_over']
    
    # Call update
    state.update()
    
    # Verify that the update method modified the data as expected
    assert state._game_data['score'] == original_score + 10
    assert state._game_data['health'] == original_health
    assert state._game_data['game_over'] == original_game_over


def test_runtime_wiring():
    """Test basic runtime wiring by running the game's run method once."""
    game = Game()
    
    # This test verifies that the game can be instantiated and run
    # without throwing an exception during the orchestration steps
    try:
        game.run()
        assert True  # If we get here, no exception was thrown
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")