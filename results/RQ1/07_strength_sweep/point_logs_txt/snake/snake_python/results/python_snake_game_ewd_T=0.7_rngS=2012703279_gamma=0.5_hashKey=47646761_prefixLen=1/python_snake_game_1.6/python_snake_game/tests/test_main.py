"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game components
can be imported and instantiated correctly, and that basic game functionality works.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_import_and_instantiation():
    """
    Test that the Game class can be imported and instantiated without errors.
    
    This verifies the basic runtime wiring of the game components.
    """
    # Initialize pygame for testing
    pygame.init()
    
    try:
        # Create a game instance with default parameters
        game = Game()
        
        # Verify that the game components were initialized correctly
        assert game is not None
        assert hasattr(game, '_snake')
        assert hasattr(game, '_food')
        assert hasattr(game, '_collision')
        assert hasattr(game, '_screen')
        assert hasattr(game, '_clock')
        
        # Verify the snake was created with correct initial position
        snake = game._snake
        assert isinstance(snake, Snake)
        assert snake.get_position() == (400, 300)  # Default center position
        
        # Verify the food was created
        food = game._food
        assert isinstance(food, Food)
        
        # Verify the collision detector was created
        collision = game._collision
        assert isinstance(collision, Collision)
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_snake_movement_and_growth():
    """
    Test basic snake movement and growth functionality.
    
    This tests one small core rule: snake movement and growth mechanics.
    """
    # Initialize pygame for testing
    pygame.init()
    
    try:
        # Create a snake instance
        snake = Snake((100, 100))
        
        # Verify initial state
        assert snake.get_position() == (100, 100)
        segments = snake.get_segments()
        assert len(segments) == 1
        assert segments[0] == (100, 100)
        
        # Test movement
        snake.move()
        new_position = snake.get_position()
        assert new_position == (110, 100)  # Moving right by 10 units
        
        # Test growth
        snake.grow()
        new_segments = snake.get_segments()
        assert len(new_segments) == 2
        assert new_segments[1] == (100, 100)  # Tail should be at original head position
        
        # Test direction change
        snake.change_direction((0, -10))  # Move up
        snake.move()
        new_position = snake.get_position()
        assert new_position == (110, 90)  # Moved up by 10 units
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_food_generation():
    """
    Test food generation functionality.
    
    Verifies that food can be generated at random positions.
    """
    # Initialize pygame for testing
    pygame.init()
    
    try:
        # Create a food instance
        food = Food(800, 600, 10)
        
        # Verify initial position
        position = food.get_position()
        assert isinstance(position, tuple)
        assert len(position) == 2
        assert position[0] % 10 == 0  # Position should align with grid
        assert position[1] % 10 == 0  # Position should align with grid
        
        # Test generating food with snake segments (should avoid overlap)
        snake = Snake((100, 100))
        segments = snake.get_segments()
        
        # Generate new food position
        food.generate_food(segments)
        new_position = food.get_position()
        
        # Verify new position doesn't overlap with snake
        assert new_position not in segments
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_collision_detection():
    """
    Test basic collision detection functionality.
    
    Verifies that collision detection works for different scenarios.
    """
    # Initialize pygame for testing
    pygame.init()
    
    try:
        # Create game components
        collision = Collision(800, 600, 10)
        snake = Snake((100, 100))
        food = Food(800, 600, 10)
        
        # Test wall collision - snake at boundary
        snake_at_boundary = Snake((0, 100))  # Head at left edge
        assert collision.check_wall_collision(snake_at_boundary) == True
        
        # Test wall collision - snake inside bounds
        snake_inside = Snake((100, 100))
        assert collision.check_wall_collision(snake_inside) == False
        
        # Test food collision - snake at food position
        food.set_position((100, 100))  # Place food at snake head
        assert collision.check_food_collision(snake, food) == True
        
        # Test food collision - snake away from food
        food.set_position((200, 200))  # Place food elsewhere
        assert collision.check_food_collision(snake, food) == False
        
        # Test self collision - snake with self overlap
        # This requires a more complex setup, so we'll just verify the method exists
        assert callable(collision.check_self_collision)
        
    finally:
        # Clean up pygame
        pygame.quit()


def test_game_integration():
    """
    Integration test for basic game flow.
    
    Tests that the main game components work together properly.
    """
    # Initialize pygame for testing
    pygame.init()
    
    try:
        # Create a game instance
        game = Game(800, 600, 10)
        
        # Verify game components are properly linked
        assert isinstance(game._snake, Snake)
        assert isinstance(game._food, Food)
        assert isinstance(game._collision, Collision)
        
        # Test that basic game properties exist
        assert hasattr(game, '_running')
        assert hasattr(game, '_score')
        
        # Verify initial game state
        assert game._running == True
        assert game._score == 0
        
        # Test that we can call methods without errors
        # Note: We're not actually running the game loop here, just checking method availability
        
        # Verify snake direction changes work
        initial_direction = game._snake.get_direction()
        game._snake.change_direction((0, -10))
        new_direction = game._snake.get_direction()
        assert new_direction == (0, -10)
        
    finally:
        # Clean up pygame
        pygame.quit()