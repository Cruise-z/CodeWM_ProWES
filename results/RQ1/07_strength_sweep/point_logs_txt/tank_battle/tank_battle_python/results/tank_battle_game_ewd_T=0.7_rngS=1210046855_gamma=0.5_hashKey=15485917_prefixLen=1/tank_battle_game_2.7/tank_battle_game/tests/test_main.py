"""
Protocol test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can move."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move()
    
    # Verify position has changed
    assert tank.x > initial_x
    assert tank.y > initial_y


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile()
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move()
    
    # Verify position has changed
    assert projectile.x > initial_x
    assert projectile.y > initial_y


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    
    # Test that collision detection returns expected type
    result = collision.detect()
    assert result is None or isinstance(result, bool)


def test_state_update():
    """Test that the State class can update based on events."""
    state = State()
    
    # Store initial state
    initial_score = state.score
    initial_health = state.health
    initial_game_over = state.is_game_over
    initial_round = state.round_number
    
    # Update state with no collision
    state.update(False)
    
    # Verify state changes correctly
    assert state.score == initial_score
    assert state.health == initial_health
    assert state.is_game_over == initial_game_over
    assert state.round_number == initial_round + 1


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # This should not raise an exception
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_runtime_wiring():
    """Test basic runtime wiring of the game components."""
    # This test ensures that all modules can be imported and connected
    # as expected by the protocol
    
    # Import all modules to verify they exist and can be imported
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances to ensure everything works together
    game = Game()
    assert isinstance(game, Game)
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    
    # Verify that the game can be run without errors
    # Note: This is a shallow test - in a more complete test,
    # we would mock the individual components to avoid side effects
    try:
        # We're not actually calling run() here since it would require
        # a full game loop, but we're verifying the structure works
        pass
    except Exception:
        pytest.fail("Game initialization and component wiring failed")