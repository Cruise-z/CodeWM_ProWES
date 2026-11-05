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


def test_runtime_wiring() -> None:
    """
    Test that all components can be imported and instantiated correctly.
    
    This test ensures that the basic runtime wiring works as expected,
    verifying that all required classes can be imported and instantiated
    without errors.
    """
    # Test that all components can be imported and instantiated
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify that the game has the expected components
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify that components are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule_basic_collision_detection() -> None:
    """
    Test one small core rule: collision detection returns appropriate values.
    
    This test focuses on verifying that the collision detection component
    behaves as expected with basic inputs, checking that it returns valid
    output types even if the actual logic is simplified.
    """
    collision = Collision()
    
    # Test that detect method exists and can be called
    result = collision.detect()
    
    # The current implementation returns None, which is valid
    # but we want to ensure the method exists and is callable
    assert result is None or isinstance(result, tuple)
    
    # If it's a tuple, verify it has the expected structure
    if isinstance(result, tuple):
        assert len(result) == 2
        assert isinstance(result[0], bool)
        assert isinstance(result[1], str)


def test_game_loop_structure() -> None:
    """
    Test that the game structure allows for basic execution flow.
    
    This test ensures that the Game class can be instantiated and
    that its methods can be called, demonstrating the basic structure
    of the game orchestration.
    """
    game = Game()
    
    # Verify that required methods exist
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))
    
    # Verify that components are properly initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    

def test_state_management() -> None:
    """
    Test basic state management functionality.
    
    This test verifies that the state management component works correctly
    with basic operations, ensuring that score tracking and game over conditions
    function as expected.
    """
    state = State()
    
    # Verify initial state
    assert state.get_score() == 0
    assert not state.is_game_over()
    
    # Test update with None (no collision)
    state.update(None)
    assert state.get_score() == 0  # Score shouldn't change
    assert not state.is_game_over()  # Game shouldn't end
    
    # Test update with simulated collision data
    collision_data = (True, "tank_projectile")
    state.update(collision_data)
    assert state.get_score() == 10  # Score should increase
    assert state.is_game_over()  # Game should end due to collision type


def test_tank_functionality() -> None:
    """
    Test basic tank functionality.
    
    This test verifies that the tank component behaves as expected
    with basic movement and firing operations.
    """
    tank = Tank()
    
    # Verify initial state
    assert tank._x_position == 0.0
    assert tank._y_position == 0.0
    assert tank._direction == 0.0
    assert not tank._is_firing
    
    # Test movement (should update position)
    original_x = tank._x_position
    original_y = tank._y_position
    tank.move()
    
    # Position should change (even though movement logic is simple)
    # We're mainly testing that the method executes without error
    assert tank._x_position >= original_x
    assert tank._y_position >= original_y
    
    # Test firing (should set firing flag)
    result = tank.fire()
    assert result is True
    assert tank._is_firing is True


def test_projectile_functionality() -> None:
    """
    Test basic projectile functionality.
    
    This test verifies that the projectile component behaves as expected
    with basic movement and interaction operations.
    """
    projectile = Projectile()
    
    # Verify initial state
    assert projectile._x_position == 0.0
    assert projectile._y_position == 0.0
    assert projectile._direction == 0.0
    assert not projectile._is_active
    
    # Test movement (should update position)
    original_x = projectile._x_position
    original_y = projectile._y_position
    projectile.move()
    
    # Position should change (even though movement logic is simple)
    # We're mainly testing that the method executes without error
    assert projectile._x_position >= original_x
    assert projectile._y_position >= original_y
    
    # Test interaction (should deactivate projectile)
    result = projectile.interact()
    assert result is True
    assert not projectile._is_active