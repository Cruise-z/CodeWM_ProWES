"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as per the protocol requirements.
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
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method():
    """Test that the Game.run() method executes without errors."""
    game = Game()
    
    # This should not raise any exceptions
    result = game.run()
    
    # Verify the return value
    assert result == "Game is running"


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(position=(5.0, 5.0))
    
    # Test that the tank can be created with a position
    assert tank._position == (5.0, 5.0)
    
    # Test that the move method exists and can be called
    tank.move(distance=2.0)
    
    # Since move is currently a stub, we just verify it doesn't error


def test_projectile_movement():
    """Test basic projectile movement functionality."""
    projectile = Projectile(position=(0.0, 0.0), velocity=(1.0, 1.0))
    
    # Test that the projectile can be created with position and velocity
    assert projectile._position == (0.0, 0.0)
    assert projectile._velocity == (1.0, 1.0)
    
    # Test that the move method exists and can be called
    projectile.move(time_step=1.0)
    
    # Since move is currently a stub, we just verify it doesn't error


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Create a tank and projectile for testing
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.5))
    
    # Test that the detect method exists and can be called
    result = collision.detect(tank, projectile)
    
    # Since collision detection is simplified, we just verify it doesn't error
    assert isinstance(result, bool)


def test_state_management():
    """Test basic game state management functionality."""
    state = State()
    
    # Test that the state can be initialized
    game_data = state.get_state()
    assert 'score' in game_data
    assert 'health' in game_data
    assert 'round' in game_data
    assert 'game_over' in game_data
    assert 'winner' in game_data
    
    # Test that we can update the state
    state.update()
    
    # Test that we can modify the score
    original_score = game_data['score']
    state.increment_score(10)
    updated_data = state.get_state()
    assert updated_data['score'] == original_score + 10
    
    # Test that we can update health
    original_health = updated_data['health']
    state.update_health(-20)
    final_data = state.get_state()
    assert final_data['health'] == original_health - 20


def test_runtime_wiring():
    """Test that all modules can be imported and connected correctly."""
    # This test ensures that the imports work and modules can be wired together
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances to ensure everything works together
    game = Game()
    assert game._tank is not None
    assert game._projectile is not None
    assert game._collision is not None
    assert game._state is not None
    
    # Verify that the game can run without errors
    result = game.run()
    assert result == "Game is running"