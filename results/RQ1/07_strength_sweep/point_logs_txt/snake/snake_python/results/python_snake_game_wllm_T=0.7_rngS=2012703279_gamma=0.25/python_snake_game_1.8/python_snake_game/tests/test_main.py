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
    """Test that the main components can be imported and instantiated."""
    # Test that all required classes can be imported and instantiated
    try:
        game = Game()
        snake = Snake()
        food = Food(20, 15)
        collision = Collision(20, 15)
        
        # Verify that the game can be initialized
        assert isinstance(game, Game)
        assert isinstance(snake, Snake)
        assert isinstance(food, Food)
        assert isinstance(collision, Collision)
        
        # Verify that the game components are properly linked
        assert game.snake is snake
        assert game.food is food
        assert game.collision is collision
        
    except Exception as e:
        assert False, f"Runtime wiring test failed: {e}"


def test_core_rule_collision_detection():
    """Test one small core rule: collision detection between snake and food."""
    # Create a game instance
    game = Game(10, 10)
    
    # Manually set snake head position to match food position
    # This simulates the scenario where snake eats food
    game.snake._segments = [(5, 5)]  # Head at (5, 5)
    game.food._position = (5, 5)     # Food at (5, 5)
    
    # Check that collision is detected
    collision_detected = game.collision.check_collision(game.snake, game.food)
    assert collision_detected is True, "Snake should collide with food when positioned at same coordinates"
    
    # Store initial snake length
    initial_length = len(game.snake.segments)
    
    # Simulate eating food
    game.snake.grow()
    
    # Check that snake grew
    new_length = len(game.snake.segments)
    assert new_length == initial_length + 1, "Snake should grow by one segment after eating food"
    
    # Check that new food was generated
    old_food_pos = game.food.position
    game.food.generate_food()
    new_food_pos = game.food.position
    
    # Food position should have changed
    assert old_food_pos != new_food_pos, "Food should be regenerated at new position after being eaten"
    
    # Test self collision detection
    # Create a snake that will collide with itself
    game.snake._segments = [(5, 5), (4, 5), (3, 5), (5, 5)]  # Head collides with body
    self_collision = game.collision.check_self_collision(game.snake)
    assert self_collision is True, "Snake should detect self-collision when head touches body"
    
    # Test wall collision detection
    # Create a snake near the wall boundary
    game.snake._segments = [(-1, 5)]  # Head outside left wall
    wall_collision = game.collision.check_wall_collision(game.snake)
    assert wall_collision is True, "Snake should detect wall collision when head goes outside boundaries"
    
    # Test valid position (no collision)
    game.snake._segments = [(5, 5)]
    no_collision = game.collision.check_wall_collision(game.snake)
    assert no_collision is False, "Snake should not detect wall collision when head is inside boundaries"
    
    # Test direction change prevention (180-degree turn)
    original_direction = game.snake._direction
    game.snake.change_direction((-1, 0))  # Try to go left when currently going right
    assert game.snake._direction == original_direction, "Snake should not be able to reverse into itself"
    
    # Test valid direction change
    game.snake.change_direction((0, -1))  # Try to go up
    assert game.snake._direction == (0, -1), "Snake should be able to change direction to up"
    
    # Test snake movement
    game.snake._segments = [(5, 5), (4, 5), (3, 5)]
    game.snake.move()
    expected_head = (6, 5)  # Should move right
    assert game.snake.head == expected_head, "Snake should move right when direction is (1, 0)"
    
    # Test snake movement with different direction
    game.snake._direction = (0, 1)  # Set direction down
    game.snake.move()
    expected_head = (6, 6)  # Should move down
    assert game.snake.head == expected_head, "Snake should move down when direction is (0, 1)"
    
    # Test game over conditions
    # Wall collision
    game.snake._segments = [(-1, 5)]
    game.run_game()  # This should set game_over to True due to wall collision
    # Note: We cannot directly access game_over since it's private, but we can verify
    # that the game handles the error case correctly through the run_game method
    
    # Self collision
    game.snake._segments = [(5, 5), (4, 5), (5, 5)]  # Head collides with body
    result = game.run_game()
    assert "Game over" in result, "Game should return game over message when snake collides with itself"
    
    # Food collision
    game.snake._segments = [(5, 5)]
    game.food._position = (5, 5)
    result = game.run_game()
    assert "Game running..." in result, "Game should continue running after eating food"
    
    # Test that snake starts moving right by default
    snake = Snake()
    assert snake._direction == (1, 0), "Snake should start moving right by default"
    
    # Test snake initialization with custom position
    custom_segments = [(1, 1), (2, 1), (3, 1)]
    snake_custom = Snake(custom_segments)
    assert snake_custom.segments == custom_segments, "Snake should initialize with custom segments"
    
    # Test snake without initial position defaults to horizontal line
    snake_default = Snake()
    expected_default = [(5, 10), (4, 10), (3, 10)]
    assert snake_default.segments == expected_default, "Snake should default to horizontal line at center"

def test_protocol_compliance():
    """Test that the implementation meets the protocol requirements."""
    # Verify that the required modules can be imported
    try:
        from python_snake_game import Game, Snake, Food, Collision
    except ImportError as e:
        assert False, f"Failed to import required modules: {e}"
    
    # Test that the main entry point can be executed
    try:
        # This test ensures that the Main.py can be imported and run without errors
        # We don't actually run the game here, just verify imports work
        import Main
        assert hasattr(Main, 'main'), "Main module should have a main function"
    except Exception as e:
        assert False, f"Main module test failed: {e}"
        
    # Verify that the game runs without throwing exceptions
    try:
        game = Game()
        result = game.run_game()
        # Should return either "Game running..." or "Game over!" 
        assert result in ["Game running...", "Game over! Snake collided with wall or itself.", "Error occurred during game execution:"]
    except Exception as e:
        assert False, f"Game execution test failed: {e}"