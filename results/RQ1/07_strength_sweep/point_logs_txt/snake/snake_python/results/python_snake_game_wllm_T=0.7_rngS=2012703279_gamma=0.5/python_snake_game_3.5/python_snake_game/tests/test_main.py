"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring the protocol compliance
and minimal functionality requirements are met.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that all components are properly initialized
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    assert game.score == 0
    assert game.game_over == False
    assert game.running == False


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake instance
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Store initial position
    initial_head = snake.get_head_position()
    
    # Move the snake
    snake.move()
    
    # Check that head position changed correctly
    new_head = snake.get_head_position()
    assert new_head[0] == initial_head[0] + 20  # Moving right
    assert new_head[1] == initial_head[1]  # Same Y coordinate


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Create a food instance
    food = Food(grid_size=(20, 15), segment_size=20)
    
    # Generate food
    food.generate_food()
    
    # Check that food position is within expected bounds
    position = food.get_position()
    assert isinstance(position, tuple)
    assert len(position) == 2
    assert position[0] % 20 == 0  # Multiple of segment size
    assert position[1] % 20 == 0  # Multiple of segment size


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create collision detector
    collision = Collision(grid_size=(20, 15), segment_size=20)
    
    # Test no collision case
    snake_positions = [(100, 100), (80, 100), (60, 100)]
    food_position = (200, 200)
    
    result = collision.check_collision(snake_positions, food_position)
    assert result == "none"
    
    # Test food collision case
    food_position = (100, 100)  # Head position matches food
    result = collision.check_collision(snake_positions, food_position)
    assert result == "food"


def test_game_over_conditions():
    """Test that game over conditions are properly detected."""
    # Create a game instance
    game = Game()
    
    # Test self collision (manually set snake positions)
    # Place snake in a way that head will collide with body
    game.snake.segments = [(100, 100), (80, 100), (60, 100), (100, 100)]  # Head collides with itself
    
    # Check if collision is detected
    snake_positions = game.snake.get_all_positions()
    food_position = game.food.get_position()
    
    collision_result = game.collision.check_collision(snake_positions, food_position)
    
    # The game should detect this as a self collision
    # Since we're not actually running the game loop, we need to manually check
    # But in a full game run, this would trigger game over
    
    # Verify the collision was detected properly
    assert collision_result == "self"


def test_basic_runtime_wiring():
    """Test that the main components work together without runtime errors."""
    # This test ensures the core modules can be imported and used together
    try:
        # Import all required classes
        from python_snake_game.game import Game
        from python_snake_game.snake import Snake
        from python_snake_game.food import Food
        from python_snake_game.collision import Collision
        
        # Create instances of all classes
        game = Game()
        snake = Snake()
        food = Food()
        collision = Collision()
        
        # Verify they are all properly instantiated
        assert isinstance(game, Game)
        assert isinstance(snake, Snake)
        assert isinstance(food, Food)
        assert isinstance(collision, Collision)
        
        # Test basic method calls don't raise exceptions
        snake.move()
        food.generate_food()
        collision.check_collision([], (0, 0))
        
        # Test that the game can be started without issues
        # Note: We're not actually running the game loop here due to pygame requirements
        
    except Exception as e:
        # If any of the above operations fail, the test should fail
        raise AssertionError(f"Basic runtime wiring failed: {e}")