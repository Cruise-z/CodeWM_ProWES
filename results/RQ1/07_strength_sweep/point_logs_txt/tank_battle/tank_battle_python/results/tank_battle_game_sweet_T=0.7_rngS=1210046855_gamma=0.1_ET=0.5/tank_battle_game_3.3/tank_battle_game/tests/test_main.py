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
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can move."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Call move method and verify it doesn't raise an exception
    tank.move(distance=1.0)


def test_tank_firing():
    """Test that the Tank class can fire a projectile."""
    tank = Tank()
    
    # Call fire method and verify it returns expected value
    result = tank.fire()
    assert result == "Projectile fired"


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0, speed=5.0)
    
    # Call move method and verify it doesn't raise an exception
    projectile.move(distance=1.0)


def test_projectile_interaction():
    """Test that the Projectile class can interact with environment."""
    projectile = Projectile()
    
    # Call interact method and verify it returns expected value
    result = projectile.interact()
    assert result == "Interaction completed"


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    
    # Test with no collision
    tank_pos = (0.0, 0.0)
    proj_positions = [(2.0, 2.0), (3.0, 3.0)]
    result = collision.detect(tank_pos, proj_positions, collision_radius=1.0)
    assert result is None
    
    # Test with collision
    proj_positions = [(0.5, 0.5), (2.0, 2.0)]
    result = collision.detect(tank_pos, proj_positions, collision_radius=1.0)
    assert result == (0, 0)


def test_state_updates():
    """Test that the State class can update game state."""
    state = State()
    
    # Verify initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["health"] == 100
    assert initial_state["round_number"] == 1
    assert initial_state["game_over"] is False
    assert initial_state["winner"] is None
    
    # Update state with projectile hit
    state.update(event="projectile_hit", damage=10)
    
    updated_state = state.get_state()
    assert updated_state["score"] == 10
    assert updated_state["health"] == 90
    
    # Reset state
    state.reset()
    
    # Verify reset state
    reset_state = state.get_state()
    assert reset_state["score"] == 0
    assert reset_state["health"] == 100
    assert reset_state["round_number"] == 1
    assert reset_state["game_over"] is False
    assert reset_state["winner"] is None


def test_game_run():
    """Test that the Game class can run without errors."""
    game = Game()
    
    # Call run method and verify it doesn't raise an exception
    # Note: This test doesn't actually verify game logic, just that
    # the method executes without error
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception:
        pytest.fail("Game.run() raised an exception")


def test_runtime_wiring():
    """Test basic runtime wiring of all components."""
    # This test ensures all modules can be imported and linked together
    # as specified in the protocol
    
    # Import all modules explicitly to ensure they're available
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances to verify they work together
    game = Game()
    
    # Verify component instantiation
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    
    # Verify that components have expected methods
    assert hasattr(game.tank, 'move')
    assert hasattr(game.tank, 'fire')
    assert hasattr(game.projectile, 'move')
    assert hasattr(game.projectile, 'interact')
    assert hasattr(game.collision, 'detect')
    assert hasattr(game.state, 'update')
    assert hasattr(game.state, 'get_state')
    assert hasattr(game.state, 'reset')
    
    # Verify that the main Game.run method exists
    assert hasattr(game, 'run')