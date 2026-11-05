"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, following the protocol requirements.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """
    Test that the Game class can be initialized properly.
    
    This test ensures that all required components are correctly set up
    when creating a new Game instance.
    """
    # Create a game instance with default dimensions
    game = Game()
    
    # Verify that the game components were initialized
    assert game is not None
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._board_width == 800
    assert game._board_height == 600
    assert game._running is False
    assert game._score == 0


def test_snake_movement():
    """
    Test basic snake movement functionality.
    
    This test verifies that the snake can move in different directions
    and that its segments are updated correctly.
    """
    # Create a snake at initial position
    snake = Snake((100, 100))
    
    # Store initial segments
    initial_segments = snake.segments
    
    # Move the snake right
    snake.change_direction("RIGHT")
    snake.move()
    
    # Verify the snake moved right
    assert snake.head == (110, 100)
    
    # Move the snake down
    snake.change_direction("DOWN")
    snake.move()
    
    # Verify the snake moved down
    assert snake.head == (110, 110)
    
    # Move the snake left
    snake.change_direction("LEFT")
    snake.move()
    
    # Verify the snake moved left
    assert snake.head == (100, 110)
    
    # Move the snake up
    snake.change_direction("UP")
    snake.move()
    
    # Verify the snake moved up
    assert snake.head == (100, 100)


def test_food_generation():
    """
    Test food generation functionality.
    
    This test ensures that food can be generated at random positions
    and that the position is updated correctly.
    """
    # Create food with default board dimensions
    food = Food()
    
    # Store initial position
    initial_position = food.position
    
    # Generate new food
    food.generate_food()
    
    # Verify that position changed
    assert food.position != initial_position
    
    # Verify that position is within valid range
    assert 0 <= food.position[0] < 800
    assert 0 <= food.position[1] < 600


def test_collision_detection():
    """
    Test basic collision detection functionality.
    
    This test checks that collision detection works for different scenarios:
    - No collision
    - Food consumption
    - Boundary collision
    - Self collision
    """
    # Create game components
    snake = Snake((100, 100))
    food = Food(800, 600)
    collision = Collision(800, 600)
    
    # Test no collision case
    result = collision.check_collision(snake, food)
    assert result == "NONE"
    
    # Test food consumption case
    # Position snake head at food position
    snake._segments = [(food.position[0], food.position[1])]
    result = collision.check_collision(snake, food)
    assert result == "FOOD"
    
    # Reset snake
    snake = Snake((100, 100))
    
    # Test boundary collision case
    # Position snake head at boundary
    snake._segments = [(-10, 100)]
    result = collision.check_collision(snake, food)
    assert result == "BOUNDARY"
    
    # Test self collision case
    # Create a snake that will collide with itself
    snake._segments = [(100, 100), (110, 100), (110, 110), (100, 110), (100, 100)]
    result = collision.check_collision(snake, food)
    assert result == "SELF"


def test_game_integration():
    """
    Integration test that verifies the basic runtime wiring of the game.
    
    This test ensures that all components work together as expected
    without breaking the fundamental game mechanics.
    """
    # Initialize pygame for this test
    pygame.init()
    
    try:
        # Create game instance
        game = Game()
        
        # Verify components exist
        assert game._snake is not None
        assert game._food is not None
        assert game._collision is not None
        
        # Verify initial state
        assert game._running is False
        assert game._score == 0
        
        # Test snake properties
        assert len(game._snake.segments) == 1
        assert game._snake.head == (100, 100)
        assert game._snake._direction == "RIGHT"
        
        # Test food properties
        assert game._food.position is not None
        
        # Test collision properties
        assert game._collision._board_width == 800
        assert game._collision._board_height == 600
        
        # Verify that we can call methods without errors
        # This doesn't test behavior, just that methods exist and can be called
        game._snake.change_direction("UP")
        game._snake.move()
        
        # Verify that we can call food generation without errors
        game._food.generate_food()
        
        # Verify that we can call collision check without errors
        collision_result = game._collision.check_collision(game._snake, game._food)
        assert collision_result in ["NONE", "FOOD", "BOUNDARY", "SELF"]
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_headless_game_functionality():
    """
    Test core game logic in a headless environment.
    
    This test focuses on the pure logic components that don't require
    pygame or GUI elements to function properly.
    """
    # Create all components without requiring display
    snake = Snake((100, 100))
    food = Food(800, 600)
    collision = Collision(800, 600)
    
    # Test snake growth
    initial_length = len(snake.segments)
    snake.grow()
    snake.move()
    
    # After growing and moving, snake should have grown by 1 segment
    assert len(snake.segments) == initial_length + 1
    
    # Test food position after generation
    old_position = food.position
    food.generate_food()
    assert food.position != old_position
    
    # Test collision handling
    # Place snake at food position to trigger food consumption
    snake._segments = [food.position]
    result = collision.check_collision(snake, food)
    assert result == "FOOD"
    
    # After food consumption, snake should grow
    initial_segments = len(snake.segments)
    snake.grow()
    snake.move()
    assert len(snake.segments) == initial_segments + 1