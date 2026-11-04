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
    
    Verifies that all required components are properly instantiated
    when creating a new Game instance.
    """
    # Create a new game instance
    game = Game()
    
    # Verify that all components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement_and_firing():
    """
    Test basic tank movement and firing functionality.
    
    This test focuses on the core rule that tanks can move and fire.
    """
    # Create a tank instance
    tank = Tank()
    
    # Verify tank initialization
    assert tank.position_x == 0.0
    assert tank.position_y == 0.0
    assert tank.direction == 0.0
    
    # Test movement (should not raise an exception)
    tank.move()
    
    # Test firing (should not raise an exception)
    tank.fire()


def test_projectile_movement_and_interaction():
    """
    Test basic projectile movement and interaction functionality.
    
    This test focuses on the core rule that projectiles can move and interact.
    """
    # Create a projectile instance
    projectile = Projectile()
    
    # Verify projectile initialization
    assert projectile.position_x == 0.0
    assert projectile.position_y == 0.0
    assert projectile.direction == 0.0
    assert projectile.speed == 5.0
    
    # Test movement (should not raise an exception)
    projectile.move()
    
    # Test interaction (should not raise an exception)
    projectile.interact()


def test_collision_detection():
    """
    Test basic collision detection functionality.
    
    This test focuses on one small core rule: collision detection between
    tank and projectile positions.
    """
    # Create a collision detector instance
    collision = Collision()
    
    # Test collision detection with no collision
    tank_pos = (0.0, 0.0)
    proj_pos = (15.0, 0.0)  # Beyond collision threshold
    result = collision.detect(tank_pos, proj_pos)
    assert result is False
    
    # Test collision detection with collision
    tank_pos = (0.0, 0.0)
    proj_pos = (5.0, 0.0)  # Within collision threshold
    result = collision.detect(tank_pos, proj_pos)
    assert result is True


def test_game_state_management():
    """
    Test basic game state management functionality.
    
    This test focuses on one small core rule: state updates and retrieval.
    """
    # Create a state manager instance
    state = State()
    
    # Verify initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["health"] == 100
    assert initial_state["game_over"] is False
    assert initial_state["winner"] == ""
    assert initial_state["round_number"] == 1
    
    # Test state update (should not raise an exception)
    state.update()
    
    # Test state reset
    state.reset()
    reset_state = state.get_state()
    assert reset_state["score"] == 0
    assert reset_state["health"] == 100
    assert reset_state["game_over"] is False
    assert reset_state["winner"] == ""
    assert reset_state["round_number"] == 1


def test_runtime_wiring():
    """
    Test basic runtime wiring of the game components.
    
    This test ensures that the main game components can be imported
    and instantiated without issues, verifying the basic runtime setup.
    """
    # Import and instantiate all components
    game = Game()
    
    # Verify that we can access all components without errors
    assert game.tank is not None
    assert game.projectile is not None
    assert game.collision is not None
    assert game.state is not None
    
    # Verify that the game can run without errors
    # Note: This doesn't actually run the full game loop,
    # just verifies that the method exists and doesn't crash
    try:
        # Call the run method which orchestrates all components
        # This should not raise any exceptions
        game.run()
    except Exception as e:
        pytest.fail(f"Game run method raised an exception: {e}")