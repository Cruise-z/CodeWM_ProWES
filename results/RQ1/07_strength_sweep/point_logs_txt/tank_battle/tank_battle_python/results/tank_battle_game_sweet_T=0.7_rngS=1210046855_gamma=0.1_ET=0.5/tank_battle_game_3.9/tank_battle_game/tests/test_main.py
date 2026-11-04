"""
Protocol test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
"""

import sys
from unittest.mock import patch
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the game can be instantiated and run without errors.
    
    This verifies the basic runtime wiring of the game components.
    """
    # Create a game instance
    game = Game()
    
    # Verify that all components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    
    # Verify that the game can be run without throwing exceptions
    try:
        # Mock the methods to avoid actual movement/printing
        with patch.object(game.tank, 'move'), \
             patch.object(game.tank, 'fire'), \
             patch.object(game.projectile, 'move'), \
             patch.object(game.projectile, 'interact'), \
             patch.object(game.collision, 'detect'), \
             patch.object(game.state, 'update'):
            
            game.run()
            
        # If we reach here, the run method executed without exception
        assert True
    except Exception as e:
        # If an exception occurred, fail the test
        assert False, f"Game.run() raised an exception: {e}"


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection between tank and projectile.
    
    This verifies the collision detection logic works correctly.
    """
    # Create instances of components
    collision = Collision()
    tank = Tank(x=0.0, y=0.0)
    projectile = Projectile(x=0.5, y=0.5)
    
    # Test collision detection when objects are close enough
    result = collision.detect(
        tank_position=(tank.x, tank.y),
        projectile_positions=[(projectile.x, projectile.y)],
        collision_radius=1.0
    )
    
    # Should detect collision since distance is sqrt(0.5^2 + 0.5^2) = sqrt(0.5) ≈ 0.707 < 1.0
    assert result is not None
    assert result == (0, 0)  # Tank index 0, projectile index 0
    
    # Test collision detection when objects are too far apart
    projectile_far = Projectile(x=2.0, y=2.0)
    result = collision.detect(
        tank_position=(tank.x, tank.y),
        projectile_positions=[(projectile_far.x, projectile_far.y)],
        collision_radius=1.0
    )
    
    # Should not detect collision since distance is sqrt(2^2 + 2^2) = sqrt(8) ≈ 2.828 > 1.0
    assert result is None
    
    # Test with multiple projectiles, one collides
    projectile_collide = Projectile(x=0.8, y=0.8)
    projectile_no_collide = Projectile(x=3.0, y=3.0)
    result = collision.detect(
        tank_position=(tank.x, tank.y),
        projectile_positions=[
            (projectile_collide.x, projectile_collide.y),
            (projectile_no_collide.x, projectile_no_collide.y)
        ],
        collision_radius=1.0
    )
    
    # Should detect collision with first projectile (index 0)
    assert result is not None
    assert result == (0, 0)  # Tank index 0, projectile index 0


def test_core_rule_state_update():
    """
    Test one small core rule: game state updates based on events.
    
    This verifies the state management logic works correctly.
    """
    # Create a state instance
    state = State()
    
    # Get initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["health"] == 100
    assert initial_state["level"] == 1
    assert initial_state["game_over"] is False
    assert initial_state["winner"] is None
    
    # Test default update
    state.update()
    updated_state = state.get_state()
    assert updated_state["level"] == 2  # Should increment level
    assert updated_state["health"] == 101  # Should increase health
    
    # Test collision event
    collision_event = {"type": "collision", "damage": 20}
    state.update(collision_event)
    collision_state = state.get_state()
    assert collision_state["health"] == 81  # 101 - 20
    
    # Test projectile fired event
    projectile_event = {"type": "projectile_fired", "points": 10}
    state.update(projectile_event)
    projectile_state = state.get_state()
    assert projectile_state["score"] == 10  # 0 + 10
    
    # Test game over event
    game_over_event = {"type": "game_over", "winner": "Player"}
    state.update(game_over_event)
    game_over_state = state.get_state()
    assert game_over_state["game_over"] is True
    assert game_over_state["winner"] == "Player"
    
    # Reset state
    state.reset()
    reset_state = state.get_state()
    assert reset_state["score"] == 0
    assert reset_state["health"] == 100
    assert reset_state["level"] == 1
    assert reset_state["game_over"] is False
    assert reset_state["winner"] is None