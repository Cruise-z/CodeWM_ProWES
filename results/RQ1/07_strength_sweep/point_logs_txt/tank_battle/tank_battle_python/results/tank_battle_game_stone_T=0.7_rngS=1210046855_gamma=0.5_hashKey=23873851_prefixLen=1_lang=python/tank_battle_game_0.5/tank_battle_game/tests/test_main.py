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
    """
    Test that the Game class can be initialized correctly.
    
    This verifies the basic runtime wiring of the game components.
    """
    # Create a game instance
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_collision_detection_basic():
    """
    Test the basic collision detection functionality.
    
    This tests one small core rule: collision detection between tank and projectile.
    """
    # Create test tank and projectile with known positions
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(5.0, 5.0))
    
    # Create collision detector
    collision = Collision()
    
    # Check for collision - should not collide since distance is sqrt(50) > 10
    result = collision.detect(tank, projectile)
    assert result is False
    
    # Test with overlapping positions
    tank_overlapping = Tank(position=(0.0, 0.0))
    projectile_overlapping = Projectile(position=(0.0, 0.0))
    
    result_overlapping = collision.detect(tank_overlapping, projectile_overlapping)
    assert result_overlapping is True


def test_game_components_interaction():
    """
    Test that game components can be accessed and their methods called.
    
    This ensures that the basic orchestration works as expected.
    """
    # Create a game instance
    game = Game()
    
    # These calls should not raise exceptions
    # They verify that the components are properly wired and accessible
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    
    # Test that we can access properties
    tank_position = game.tank.position
    projectile_position = game.projectile.position
    
    # Basic assertions to ensure properties work
    assert isinstance(tank_position, tuple)
    assert isinstance(projectile_position, tuple)
    
    # Test that we can call methods (they should not raise exceptions)
    # Note: These methods currently just print messages, so we're mainly
    # testing that they don't throw errors
    try:
        game.tank.move()
        game.tank.fire()
        game.projectile.move()
        game.projectile.interact()
        game.collision.detect(game.tank, game.projectile)
        game.state.update()
    except Exception as e:
        pytest.fail(f"Unexpected exception when calling component methods: {e}")


def test_state_management():
    """
    Test basic state management functionality.
    
    Verifies that the state system can be initialized and accessed.
    """
    # Create state instance
    state = State()
    
    # Check initial state values
    game_data = state.game_data
    assert isinstance(game_data, dict)
    assert game_data['score'] == 0
    assert game_data['health'] == 100
    assert game_data['level'] == 1
    assert game_data['game_over'] is False
    
    # Test getter methods
    assert state.get_score() == 0
    assert state.get_health() == 100
    assert state.get_level() == 1
    assert state.is_game_over() is False