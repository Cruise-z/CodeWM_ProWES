"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that manages the game lifecycle and interactions.
    
    This class handles the game loop, user input, and coordination between
    game entities like Snake, Food, and Collision detection.
    """
    
    def __init__(self, board_width: int = 20, board_height: int = 15):
        """
        Initialize the game with specified board dimensions.
        
        Args:
            board_width: The width of the game board in grid cells
            board_height: The height of the game board in grid cells
        """
        self._board_width = board_width
        self._board_height = board_height
        self._cell_size = 20  # Size of each grid cell in pixels
        
        # Initialize game entities
        self._snake = Snake(
            initial_position=(board_width // 2, board_height // 2),
            initial_length=3
        )
        self._food = Food(board_width, board_height)
        self._collision = Collision(board_width, board_height)
        
        # Game state
        self._score = 0
        self._game_over = False
        
        # Pygame setup
        pygame.init()
        self._screen = pygame.display.set_mode(
            (board_width * self._cell_size, board_height * self._cell_size)
        )
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
    def _handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        
        Processes keyboard events to change the snake's movement direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self._snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction((1, 0))
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if self._collision.check_collision(self._snake, self._food):
            self._game_over = True
            return
        
        # Check if snake ate the food
        if self._collision.check_snake_food_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            
            # Increase score
            self._score += 10
            
            # Generate new food position
            self._food.regenerate(self._snake.get_segments())
    
    def _draw_game(self) -> None:
        """
        Draw the current game state to the screen.
        
        Renders the snake, food, and score on the game display.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.get_segments():
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(
                    segment[0] * self._cell_size,
                    segment[1] * self._cell_size,
                    self._cell_size,
                    self._cell_size
                )
            )
        
        # Draw food
        food_pos = self._food.get_position()
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),  # Red color
            pygame.Rect(
                food_pos[0] * self._cell_size,
                food_pos[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the game execution flow, handling input, updating state,
        and rendering the display.
        
        Returns:
            A string indicating the game result ("game_over" or "quit")
        """
        # Game loop
        while not self._game_over:
            # Handle user input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
        
        # Clean up pygame resources
        pygame.quit()
        
        # Return game result
        return "game_over"