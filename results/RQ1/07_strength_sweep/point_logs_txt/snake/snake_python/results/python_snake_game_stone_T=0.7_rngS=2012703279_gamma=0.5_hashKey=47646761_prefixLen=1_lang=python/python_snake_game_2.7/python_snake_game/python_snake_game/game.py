"""
Game orchestration module for the Python Snake Game.

This module manages the overall game lifecycle, including initializing game components,
handling game events, updating game state, and determining game outcomes.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the snake game mechanics.
    
    This class handles the main game loop, event processing, and coordination
    between game components like snake, food, and collision detection.
    """
    
    def __init__(self, board_width: int = 800, board_height: int = 600, cell_size: int = 10):
        """
        Initialize the game with specified board dimensions.
        
        Args:
            board_width: Width of the game board in pixels (default: 800)
            board_height: Height of the game board in pixels (default: 600)
            cell_size: Size of each grid cell in pixels (default: 10)
        """
        self._board_width = board_width
        self._board_height = board_height
        self._cell_size = cell_size
        
        # Initialize game components
        self._snake = Snake()
        self._food = Food(board_width, board_height, cell_size)
        self._collision = Collision(board_width, board_height, cell_size)
        
        # Game state
        self._game_over = False
        self._score = 0
    
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score
        """
        return self._score
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Handles game events, updates game state, and determines game outcome.
        
        Returns:
            String indicating the game result ("game_over" or "quit")
        """
        # Initialize pygame
        pygame.init()
        
        # Set up the display
        screen = pygame.display.set_mode((self._board_width, self._board_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up the clock for controlling game speed
        clock = pygame.time.Clock()
        
        # Generate initial food
        self._food.generate_food()
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle direction changes
                    if event.key == pygame.K_UP:
                        self._snake.change_direction("UP")
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction("DOWN")
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction("LEFT")
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction("RIGHT")
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game(screen)
            
            # Control game speed
            clock.tick(10)  # Adjust speed here (frames per second)
        
        # Clean up
        pygame.quit()
        
        # Return game result
        if self._game_over:
            return "game_over"
        else:
            return "quit"
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving the snake, checking collisions, and handling food consumption.
        """
        if self._game_over:
            return
        
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if (self._collision.check_wall_collision(self._snake.head) or
            self._collision.check_self_collision(self._snake)):
            self._game_over = True
            return
        
        # Check for food collision
        if self._collision.check_food_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            
            # Increase score
            self._score += 10
            
            # Generate new food
            self._food.generate_food()
    
    def _draw_game(self, screen: pygame.Surface) -> None:
        """
        Draw the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Fill the screen with black background
        screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._cell_size, self._cell_size)
            )
        
        # Draw the food
        if not self._food.is_eaten:
            pygame.draw.rect(
                screen,
                (255, 0, 0),  # Red color
                pygame.Rect(self._food.position[0], self._food.position[1], self._cell_size, self._cell_size)
            )
        
        # Update the display
        pygame.display.flip()
    
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake.reset()
        self._food.reset()
        self._game_over = False
        self._score = 0
        self._food.generate_food()