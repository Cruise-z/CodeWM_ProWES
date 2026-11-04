"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It verifies that the game components can be imported and instantiated properly,
and that the core game logic flows as expected.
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
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')


def test_tank_initialization():
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    assert tank is not None
    assert tank._position == (0.0, 0.0)
    assert tank._is_firing is False


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert projectile._position == (0.0, 0.0)
    assert projectile._is_active is False


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None


def test_state_initialization():
    """Test that the State class can be initialized with default values."""
    state = State()
    assert state is not None
    expected_data = {
        "score": 0,
        "round": 1,
        "game_over": False,
        "winner": None
    }
    assert state._game_data == expected_data


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_move_method_exists():
    """Test that the Tank class has a move method."""
    tank = Tank()
    assert hasattr(tank, 'move')
    assert callable(getattr(tank, 'move'))


def test_tank_fire_method_exists():
    """Test that the Tank class has a fire method."""
    tank = Tank()
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'fire'))


def test_projectile_move_method_exists():
    """Test that the Projectile class has a move method."""
    projectile = Projectile()
    assert hasattr(projectile, 'move')
    assert callable(getattr(projectile, 'move'))


def test_projectile_interact_method_exists():
    """Test that the Projectile class has an interact method."""
    projectile = Projectile()
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'interact'))


def test_collision_detect_method_exists():
    """Test that the Collision class has a detect method."""
    collision = Collision()
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))


def test_state_update_method_exists():
    """Test that the State class has an update method."""
    state = State()
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))


def test_game_components_are_correct_types():
    """Test that Game contains correct types of components."""
    game = Game()
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement_changes_position():
    """Test that moving the tank changes its position."""
    tank = Tank()
    original_position = tank._position
    tank.move()
    assert tank._position != original_position
    assert tank._position[0] == original_position[0] + 1.0


def test_tank_firing_sets_correct_state():
    """Test that firing the tank sets the correct state."""
    tank = Tank()
    assert tank._is_firing is False
    tank.fire()
    assert tank._is_firing is True


def test_projectile_movement_changes_position():
    """Test that moving the projectile changes its position."""
    projectile = Projectile()
    original_position = projectile._position
    projectile.move()
    assert projectile._position != original_position
    assert projectile._position[0] == original_position[0] + 2.0


def test_projectile_interaction_deactivates_projectile():
    """Test that interacting with the projectile deactivates it."""
    projectile = Projectile()
    # Activate the projectile first
    projectile._is_active = True
    assert projectile._is_active is True
    projectile.interact()
    assert projectile._is_active is False


def test_collision_detection_returns_boolean():
    """Test that collision detection returns a boolean value."""
    collision = Collision()
    result = collision.detect()
    assert isinstance(result, bool)


def test_state_update_changes_score():
    """Test that updating the state changes the score."""
    state = State()
    original_score = state._game_data["score"]
    state.update()
    assert state._game_data["score"] == original_score + 10


def test_state_update_handles_game_over_condition():
    """Test that updating the state can handle game over condition."""
    state = State()
    # Set score high enough to trigger game over
    state._game_data["score"] = 100
    state.update()
    assert state._game_data["game_over"] is True
    assert state._game_data["winner"] == "Player"


def test_state_update_handles_round_progression():
    """Test that updating the state can handle round progression."""
    state = State()
    # Set score to trigger round progression
    state._game_data["score"] = 50
    original_round = state._game_data["round"]
    state.update()
    assert state._game_data["round"] == original_round + 1