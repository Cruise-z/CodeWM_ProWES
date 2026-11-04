"""
Protocol test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game implementation.
"""

import sys
from pathlib import Path

# Add the project root to the Python path to ensure imports work correctly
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
    assert game is not None
    assert isinstance(game, Game)


def test_tank_initialization():
    """Test that the Tank class can be initialized without errors."""
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)


def test_projectile_initialization():
    """Test that the Projectile class can be initialized without errors."""
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)


def test_collision_initialization():
    """Test that the Collision class can be initialized without errors."""
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """Test that the State class can be initialized without errors."""
    state = State()
    assert state is not None
    assert isinstance(state, State)


def test_game_components_exist():
    """Test that the Game class contains all expected components."""
    game = Game()
    
    # Check that the game has the expected private attributes
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Check that the components are of the correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_core_rule_collision_detection():
    """Test one small core rule: collision detection returns a boolean."""
    collision = Collision()
    result = collision.detect()
    assert isinstance(result, bool)


def test_core_rule_state_update():
    """Test one small core rule: state update method executes without error."""
    state = State()
    try:
        state.update()
        # If we reach here, the method executed without raising an exception
        assert True
    except Exception:
        assert False, "State.update() raised an exception"


def test_runtime_wiring():
    """Test basic runtime wiring by running the game's main components."""
    # This test ensures the main components can be imported and instantiated
    # as expected in the runtime environment
    game = Game()
    
    # Verify that each component can be accessed and called
    # These calls should not raise exceptions
    game._tank.move()
    game._tank.fire()
    game._projectile.move()
    game._projectile.interact()
    game._collision.detect()
    game._state.update()
    
    # Verify that the game's run method exists and is callable
    assert callable(game.run)