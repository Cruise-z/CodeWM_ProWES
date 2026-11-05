"""
Protocol-level test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
"""

import sys
from pathlib import Path

# Add the project root to the path to allow imports
project_root = Path(__file__).parent.parent
sys.path.insert(0, str(project_root))

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    game = Game()
    assert isinstance(game, Game)


def test_tank_initialization():
    """Test that the Tank class can be initialized without errors."""
    tank = Tank()
    assert isinstance(tank, Tank)


def test_projectile_initialization():
    """Test that the Projectile class can be initialized without errors."""
    projectile = Projectile()
    assert isinstance(projectile, Projectile)


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized without errors."""
    state = State()
    assert isinstance(state, State)


def test_game_components_are_correct_types():
    """Test that Game contains the correct types of components."""
    game = Game()
    
    # Verify that the game has the expected components
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_core_rule_simple_collision_detection():
    """Test one small core rule: collision detection returns a boolean."""
    collision = Collision()
    
    # The detect method should return a boolean
    result = collision.detect()
    assert isinstance(result, bool)


def test_core_rule_simple_state_update():
    """Test one small core rule: state update modifies internal state."""
    state = State()
    
    # Store initial score
    initial_score = state._score
    
    # Update state
    state.update()
    
    # Score should have increased
    assert state._score > initial_score


def test_runtime_wiring_basic():
    """Test basic runtime wiring by creating and running a minimal game flow."""
    # This test ensures that all the modules can be imported and linked together
    game = Game()
    
    # Verify we can call the run method without exceptions
    # Note: run() contains print statements, so we're mainly testing the wiring
    try:
        game.run()
        # If we get here without exception, the wiring is working
        assert True
    except Exception as e:
        # If there's an exception, fail the test
        assert False, f"Runtime wiring failed with exception: {e}"