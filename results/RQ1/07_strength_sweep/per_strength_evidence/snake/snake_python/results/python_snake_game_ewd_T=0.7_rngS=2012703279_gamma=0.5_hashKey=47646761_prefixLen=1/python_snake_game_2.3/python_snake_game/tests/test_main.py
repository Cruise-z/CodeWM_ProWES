"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring compliance with the project protocol.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """
    Test that the Game class can be initialized without errors.
    
    This verifies the basic runtime wiring of the game components.
    """
    # Initialize pygame before creating game instance
    pygame.init()
    
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that game components were initialized correctly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert game.segment_size == 20
    
    # Verify snake and food were created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    
    # Cleanup
    pygame.quit()


def test_snake_movement():
    """
    Test basic snake movement functionality.
    
    This tests one small core rule: snake movement in a given direction.
    """
    # Initialize pygame
    pygame.init()
    
    # Create a snake at a known position
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Store initial position
    original_head = snake.get_head_position()
    
    # Move the snake
    snake.move()
    
    # Check that head position changed according to direction
    new_head = snake.get_head_position()
    
    # Default direction is (1, 0) - moving right
    expected_x = original_head[0] + 20  # segment_size = 20
    expected_y = original_head[1]
    
    assert new_head[0] == expected_x
    assert new_head[1] == expected_y
    
    # Cleanup
    pygame.quit()


def test_food_generation():
    """
    Test that food can be generated at random positions.
    
    This verifies the food generation functionality.
    """
    # Initialize pygame
    pygame.init()
    
    # Create food with specific grid dimensions
    grid_width = 10
    grid_height = 10
    segment_size = 20
    
    food = Food(grid_width, grid_height, segment_size)
    
    # Verify initial position is set
    position = food.get_position()
    assert isinstance(position, tuple)
    assert len(position) == 2
    
    # Verify position is within grid bounds
    x, y = position
    assert 0 <= x < grid_width * segment_size
    assert 0 <= y < grid_height * segment_size
    
    # Generate new food and verify it's different
    old_position = food.get_position()
    food.generate_food()
    new_position = food.get_position()
    
    # Positions might be the same due to randomness, but let's ensure
    # the method executes without error
    assert isinstance(new_position, tuple)
    
    # Cleanup
    pygame.quit()


def test_collision_detection():
    """
    Test basic collision detection between snake and food.
    
    This tests one small core rule: collision detection.
    """
    # Initialize pygame
    pygame.init()
    
    # Create snake and food at the same position
    segment_size = 20
    position = (100, 100)
    
    snake = Snake(position, segment_size)
    food = Food(40, 30, segment_size)
    food.position = position  # Force food to same position as snake
    
    # Check for collision
    collision_result = Collision.check_snake_food_collision(snake, food)
    
    # Should detect collision since they're at the same position
    assert collision_result is True
    
    # Create snake and food at different positions
    snake2 = Snake((50, 50), segment_size)
    food2 = Food(40, 30, segment_size)
    food2.position = (150, 150)  # Different position
    
    # Check for no collision
    collision_result2 = Collision.check_snake_food_collision(snake2, food2)
    
    # Should not detect collision since they're at different positions
    assert collision_result2 is False
    
    # Cleanup
    pygame.quit()


def test_game_loop_basic():
    """
    Test basic game loop functionality.
    
    This test ensures the game can be instantiated and basic operations work.
    """
    # Initialize pygame
    pygame.init()
    
    # Create a minimal game instance
    game = Game(screen_width=400, screen_height=300, 
                grid_width=20, grid_height=15, segment_size=20)
    
    # Verify game components are properly set up
    assert game.screen_width == 400
    assert game.screen_height == 300
    assert game.grid_width == 20
    assert game.grid_height == 15
    assert game.segment_size == 20
    
    # Verify snake starts at center of grid
    center_x = game.grid_width // 2 * game.segment_size
    center_y = game.grid_height // 2 * game.segment_size
    snake_head = game.snake.get_head_position()
    
    assert snake_head[0] == center_x
    assert snake_head[1] == center_y
    
    # Cleanup
    pygame.quit()