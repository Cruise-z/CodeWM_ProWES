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
    
    # Test reset functionality
    original_pos = food.position
    food.reset(seed=123)
    new_pos = food.position
    
    # Positions should be different due to different seed
    assert original_pos != new_pos, "Food position should change after reset"
    
    print("Food generation test passed")


def test_collision_boundaries():
    """Test boundary collision detection."""
    # Create a collision detector
    collision = Collision(10, 10)
    
    # Test case 1: Snake head inside boundary (no collision)
    snake_inside = Snake([(5, 5)])
    collision_result = collision.check_boundary_collision(snake_inside)
    assert collision_result is False, "Snake inside boundary should not collide"
    
    # Test case 2: Snake head outside boundary (collision)
    snake_outside = Snake([(-1, 5)])  # Head outside left boundary
    collision_result = collision.check_boundary_collision(snake_outside)
    assert collision_result is True, "Snake outside boundary should collide"
    
    # Test case 3: Snake head outside top boundary
    snake_outside_top = Snake([(5, -1)])  # Head outside top boundary
    collision_result = collision.check_boundary_collision(snake_outside_top)
    assert collision_result is True, "Snake outside top boundary should collide"
    
    # Test case 4: Snake head outside right boundary
    snake_outside_right = Snake([(10, 5)])  # Head outside right boundary
    collision_result = collision.check_boundary_collision(snake_outside_right)
    assert collision_result is True, "Snake outside right boundary should collide"
    
    # Test case 5: Snake head outside bottom boundary
    snake_outside_bottom = Snake([(5, 10)])  # Head outside bottom boundary
    collision_result = collision.check_boundary_collision(snake_outside_bottom)
    assert collision_result is True, "Snake outside bottom boundary should collide"
    
    print("Boundary collision test passed")


def test_self_collision():
    """Test self-collision detection."""
    # Create a collision detector
    collision = Collision(10, 10)
    
    # Test case 1: Snake with no self collision
    snake_no_collision = Snake([(5, 5), (4, 5), (3, 5)])
    collision_result = collision.check_self_collision(snake_no_collision)
    assert collision_result is False, "Snake with no self intersection should not collide"
    
    # Test case 2: Snake with self collision (head intersects body)
    snake_with_collision = Snake([(5, 5), (4, 5), (5, 5)])  # Head intersects body
    collision_result = collision.check_self_collision(snake_with_collision)
    assert collision_result is True, "Snake with self intersection should collide"
    
    print("Self collision test passed")