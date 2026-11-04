"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring compliance with the specified protocol.
"""

import sys
from unittest.mock import patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main components can be imported and instantiated correctly."""
    # Test that all required classes can be imported and instantiated
    try:
        # Test Game instantiation
        game = Game()
        
        # Test Snake instantiation
        snake = Snake()
        
        # Test Food instantiation
        food = Food(grid_width=20, grid_height=15)
        
        # Test Collision instantiation
        collision = Collision(grid_width=20, grid_height=15)
        
        # Verify that the game has the expected attributes
        assert hasattr(game, '_snake')
        assert hasattr(game, '_food')
        assert hasattr(game, '_collision_detector')
        assert hasattr(game, '_game_over')
        assert hasattr(game, '_score')
        
        # Verify that the snake has the expected attributes
        assert hasattr(snake, '_segments')
        assert hasattr(snake, '_direction')
        
        # Verify that the food has the expected attributes
        assert hasattr(food, '_grid_width')
        assert hasattr(food, '_grid_height')
        assert hasattr(food, '_position')
        
        # Verify that the collision detector has the expected attributes
        assert hasattr(collision, '_grid_width')
        assert hasattr(collision, '_grid_height')
        
        # Test that the game can be run without exceptions
        result = game.run_game()
        assert isinstance(result, str)
        
        print("Runtime wiring test passed")
        
    except Exception as e:
        print(f"Runtime wiring test failed: {e}")
        raise


def test_core_rule_collision_detection():
    """Test one small core rule: collision detection between snake and food."""
    # Create a game instance
    game = Game()
    
    # Manually set up a scenario where snake head is at the same position as food
    # This simulates a collision scenario
    game._snake = Snake([(5, 5)])  # Snake head at position (5, 5)
    game._food = Food(20, 15)      # Food object
    game._food._position = (5, 5)  # Place food at same position as snake head
    
    # Test collision detection
    collision_result = game._collision_detector.check_collision(
        game._snake, 
        game._food
    )
    
    # Verify that collision is detected when snake head and food are at same position
    assert collision_result is True, "Snake should collide with food at same position"
    
    # Test that no collision occurs when positions don't match
    game._food._position = (10, 10)  # Move food to different position
    collision_result = game._collision_detector.check_collision(
        game._snake, 
        game._food
    )
    
    assert collision_result is False, "Snake should not collide with food at different position"
    
    print("Core rule collision detection test passed")


def test_game_state_access():
    """Test that game state can be accessed properly."""
    # Create a game instance
    game = Game()
    
    # Get the game state
    state = game.get_game_state()
    
    # Verify that the returned state is a dictionary
    assert isinstance(state, dict)
    
    # Verify that the expected keys are present
    expected_keys = ["snake_segments", "food_position", "game_over", "score"]
    for key in expected_keys:
        assert key in state, f"Missing key '{key}' in game state"
    
    # Verify that the values have correct types
    assert isinstance(state["snake_segments"], list)
    assert isinstance(state["food_position"], tuple)
    assert isinstance(state["game_over"], bool)
    assert isinstance(state["score"], int)
    
    print("Game state access test passed")


def test_snake_movement():
    """Test that snake movement works correctly."""
    # Create a snake instance
    snake = Snake([(5, 5), (4, 5), (3, 5)])  # Horizontal snake
    
    # Store initial position
    initial_segments = snake.segments[:]
    
    # Move the snake
    snake.move()
    
    # Check that the snake moved correctly (head moved right, tail followed)
    expected_head = (6, 5)  # Head should have moved right
    expected_tail = (4, 5)  # Tail should have moved to previous head position
    
    # Verify head position
    assert snake.head == expected_head, f"Expected head at {expected_head}, got {snake.head}"
    
    # Verify overall segments (should be shifted)
    expected_segments = [expected_head, (5, 5), (4, 5)]
    assert snake.segments == expected_segments, f"Expected segments {expected_segments}, got {snake.segments}"
    
    print("Snake movement test passed")


def test_food_generation():
    """Test that food generation works correctly."""
    # Create a food instance
    food = Food(20, 15, seed=42)  # Fixed seed for reproducibility
    
    # Generate food multiple times
    positions = []
    for _ in range(5):
        food.generate_food()
        positions.append(food.position)
    
    # All generated positions should be within grid bounds
    for pos in positions:
        x, y = pos
        assert 0 <= x < 20, f"X coordinate {x} out of bounds"
        assert 0 <= y < 15, f"Y coordinate {y} out of bounds"
    
    print("Food generation test passed")


def test_boundary_collision():
    """Test boundary collision detection."""
    # Create a collision detector
    collision = Collision(10, 10)
    
    # Create a snake near the boundary
    snake = Snake([(9, 5)])  # Snake head at right boundary
    
    # Check boundary collision - should be True
    result = collision.check_boundary_collision(snake)
    assert result is True, "Snake should collide with right boundary"
    
    # Create a snake inside the boundary
    snake_inside = Snake([(5, 5)])  # Snake head inside grid
    
    # Check boundary collision - should be False
    result = collision.check_boundary_collision(snake_inside)
    assert result is False, "Snake should not collide with boundary when inside"
    
    print("Boundary collision test passed")


def test_self_collision():
    """Test self-collision detection."""
    # Create a collision detector
    collision = Collision(10, 10)
    
    # Create a snake that will collide with itself (head overlapping body)
    snake = Snake([(5, 5), (4, 5), (3, 5), (5, 5)])  # Head overlaps body
    
    # Check self collision - should be True
    result = collision.check_self_collision(snake)
    assert result is True, "Snake should collide with itself"
    
    # Create a snake that does not collide with itself
    snake_safe = Snake([(5, 5), (4, 5), (3, 5)])
    
    # Check self collision - should be False
    result = collision.check_self_collision(snake_safe)
    assert result is False, "Snake should not collide with itself"
    
    print("Self collision test passed")