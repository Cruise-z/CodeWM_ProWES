"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It verifies that the game components can be imported and instantiated properly,
and that the core game loop executes without errors.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_components_can_be_imported_and_instantiated():
    """
    Test that all game components can be imported and instantiated successfully.
    
    This ensures the basic runtime wiring works correctly and that all
    required classes can be created without issues.
    """
    # Test that each component can be instantiated
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    game = Game()
    
    # Verify that the components have the expected types
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    assert isinstance(game, Game)


def test_game_run_method_executes_without_errors():
    """
    Test that the game's run method executes without throwing exceptions.
    
    This verifies that the core game orchestration works correctly
    and that all component methods can be called in sequence.
    """
    # Create a game instance
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        # If we reach here, the run method executed successfully
        assert True
    except Exception as e:
        # If an exception was raised, fail the test with the error details
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_collision_detection_basic_functionality():
    """
    Test basic collision detection functionality.
    
    This focuses on one small core rule: collision detection between
    a tank and a projectile.
    """
    # Create test objects
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.5))
    collision = Collision()
    
    # Test collision detection
    result = collision.detect(tank, projectile)
    
    # With default collision radius of 1.0, these positions should collide
    # Distance = sqrt((0.5-0)^2 + (0.5-0)^2) = sqrt(0.5) ≈ 0.707 < 1.0
    assert result is True
    
    # Check that collision was recorded
    collisions = collision.get_collisions()
    assert len(collisions) == 1
    assert collisions[0][0] is tank
    assert collisions[0][1] is projectile
    
    # Clear collisions and verify they're gone
    collision.clear_collisions()
    assert len(collision.get_collisions()) == 0


def test_game_state_management():
    """
    Test basic game state management functionality.
    
    This verifies that the state manager can update and retrieve game state correctly.
    """
    state = State()
    
    # Get initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["lives"] == 3
    assert initial_state["level"] == 1
    assert initial_state["game_over"] is False
    assert initial_state["winner"] is None
    
    # Modify state
    state.increment_score(10)
    state.decrement_lives()
    state.set_game_over(True)
    state.set_winner("Player1")
    
    # Check updated state
    updated_state = state.get_state()
    assert updated_state["score"] == 10
    assert updated_state["lives"] == 2
    assert updated_state["game_over"] is True
    assert updated_state["winner"] == "Player1"
    
    # Test setting state directly
    new_state = {"score": 50, "lives": 1, "level": 2}
    state.set_state(new_state)
    assert state.get_state()["score"] == 50
    assert state.get_state()["lives"] == 1
    assert state.get_state()["level"] == 2