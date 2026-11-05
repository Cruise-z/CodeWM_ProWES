"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the game can be instantiated and run without errors."""
    # Initialize pygame for testing
    pygame.init()
    
    try:
        # Test that we can create a game instance
        game = Game()
        
        # Verify that game components are properly initialized
        assert game is not None
        assert hasattr(game, '_snake')
        assert hasattr(game, '_food')
        assert hasattr(game, '_collision')
        assert hasattr(game, '_score')
        assert hasattr(game, '_game_over')
        assert hasattr(game, '_paused')
        
        # Verify that the snake component is correctly created
        assert isinstance(game._snake, Snake)
        
        # Verify that the food component is correctly created
        assert isinstance(game._food, Food)
        
        # Verify that the collision component is correctly created
        assert isinstance(game._collision, Collision)
        
        # Verify default values
        assert game.get_score() == 0
        assert game.is_game_over() == False
        assert game.is_paused() == False
        
    finally:
        pygame.quit()


def test_core_rule():
    """Test one small core rule: snake movement and collision detection."""
    # Initialize pygame for testing
    pygame.init()
    
    try:
        # Create a simple game instance for testing
        game = Game(screen_width=400, screen_height=400, grid_size=(20, 20))
        
        # Test initial snake position
        initial_head = game._snake.get_head()
        assert initial_head == (100, 100)
        
        # Test snake movement
        game._snake.move()
        new_head = game._snake.get_head()
        assert new_head == (110, 100)  # Should have moved right by 10 units
        
        # Test changing direction
        game._snake.change_direction((0, -10))  # Move up
        game._snake.move()
        new_head = game._snake.get_head()
        assert new_head == (110, 90)  # Should have moved up by 10 units
        
        # Test wall collision
        # Reset snake to edge of grid
        game._snake.reset((0, 0))
        game._snake.change_direction((-10, 0))  # Move left
        game._snake.move()
        head = game._snake.get_head()
        # Snake should not move left beyond grid boundary
        assert head == (0, 0)
        
        # Test self collision (simple case)
        game._snake.reset((100, 100))
        game._snake.change_direction((10, 0))
        game._snake.move()  # Head moves to (110, 100)
        game._snake.change_direction((0, 10))
        game._snake.move()  # Head moves to (110, 110)
        game._snake.change_direction((-10, 0))
        game._snake.move()  # Head moves to (100, 110)
        game._snake.change_direction((0, -10))
        game._snake.move()  # Head moves to (100, 100) - back to start
        # This creates a simple self collision scenario
        
        # Test food generation
        snake_body = game._snake.get_body()
        game._food.generate_food(snake_body)
        food_pos = game._food.get_position()
        assert isinstance(food_pos, tuple)
        assert len(food_pos) == 2
        
        # Test food collision
        game._snake.reset((0, 0))
        game._food.reset((0, 0))
        head = game._snake.get_head()
        food_pos = game._food.get_position()
        result = game._collision.check_food_collision(head, food_pos)
        assert result == True
        
    finally:
        pygame.quit()