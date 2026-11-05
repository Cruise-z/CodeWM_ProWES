"""
Protocol test for the tank battle game.

This test file ensures that the basic runtime wiring and core game rules work correctly.
It verifies that all core modules can be imported and used together as expected.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization() -> None:
    """Test that the Game class initializes correctly."""
    game = Game()
    assert game is not None
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')


def test_tank_initialization() -> None:
    """Test that the Tank class initializes correctly."""
    tank = Tank()
    assert tank is not None
    assert hasattr(tank, '_x')
    assert hasattr(tank, '_y')
    assert hasattr(tank, '_health')
    assert hasattr(tank, '_firing_cooldown')


def test_projectile_initialization() -> None:
    """Test that the Projectile class initializes correctly."""
    projectile = Projectile(10.0, 20.0)
    assert projectile is not None
    assert hasattr(projectile, '_x')
    assert hasattr(projectile, '_y')
    assert hasattr(projectile, '_speed')
    assert hasattr(projectile, '_is_active')


def test_collision_detection() -> None:
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    assert collision is not None
    assert callable(getattr(collision, 'detect', None))


def test_state_initialization() -> None:
    """Test that the State class initializes correctly."""
    state = State()
    assert state is not None
    assert hasattr(state, '_game_over')
    assert hasattr(state, '_score')
    assert hasattr(state, '_round_number')


def test_basic_runtime_wiring() -> None:
    """Test that all core modules can be imported and instantiated together."""
    # Create instances of all core components
    tank = Tank()
    projectile = Projectile(0.0, 0.0)
    collision = Collision()
    state = State()
    game = Game()
    
    # Verify all objects were created successfully
    assert tank is not None
    assert projectile is not None
    assert collision is not None
    assert state is not None
    assert game is not None
    
    # Verify that the game can be run without errors
    # Note: This is a basic test - actual game loop execution 
    # would require more complex mocking
    result = game.run()
    assert isinstance(result, str)
    assert len(result) > 0


def test_core_rule_integration() -> None:
    """Test integration of core game rules through a simple scenario."""
    # Create components
    tank = Tank()
    projectile = Projectile(0.0, 0.0)
    collision = Collision()
    state = State()
    
    # Test tank firing logic
    assert tank.should_fire() == True
    
    # Test projectile movement
    original_y = projectile.get_position()[1]
    projectile.move()
    new_y = projectile.get_position()[1]
    assert new_y > original_y
    
    # Test collision detection (should return False for non-overlapping)
    # We're not actually testing a real collision here since positions are 
    # not set up to overlap, but testing the method works
    try:
        collision_result = collision.detect(tank, projectile)
        assert isinstance(collision_result, bool)
    except Exception:
        pytest.fail("Collision detection method failed")


def test_module_imports() -> None:
    """Test that all required modules can be imported successfully."""
    # These imports are already tested implicitly above, but let's make sure
    # we can access everything from the modules directly
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Verify we can create instances
    game = Game()
    tank = Tank()
    projectile = Projectile(1.0, 1.0)
    collision = Collision()
    state = State()
    
    assert game is not None
    assert tank is not None
    assert projectile is not None
    assert collision is not None
    assert state is not None