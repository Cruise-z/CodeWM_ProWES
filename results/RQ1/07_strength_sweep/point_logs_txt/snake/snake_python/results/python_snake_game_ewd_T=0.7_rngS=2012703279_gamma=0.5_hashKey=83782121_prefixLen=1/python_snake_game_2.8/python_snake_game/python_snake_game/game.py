"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that manages the game lifecycle and interactions.
    
    This class handles the game loop, user input, and coordination between
    the snake, food, and collision systems.
    """

    def __init__(self, screen_size: Tuple[int, int] = (800, 600), 
                 grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the game with screen and grid dimensions.
        
        Args:
            screen_size: The dimensions of the game window (width, height)
            grid_size: The dimensions of the game grid (width, height)
        """
        self._screen_size = screen_size
        self._grid_size = grid_size
        self._cell_size = (
            screen_size[0] // grid_size[0],
            screen_size[1] // grid_size[1]
        )
        
        # Initialize game objects
        self._snake = Snake()
        self._food = Food(grid_size)
        self._collision = Collision()
        
        # Game state
        self._score = 0
        self._game_over = False
        
    def _handle_input(self) -> None:
        """
        Handle user input for snake direction changes.
        
        This method processes keyboard events to change the snake's direction
        while preventing 180-degree turns.
        """
        keys = pygame.key.get_pressed()
        
        # Determine new direction based on pressed keys
        new_direction = self._snake.get_segments()[0]  # Default to current direction
        
        if keys[pygame.K_UP]:
            new_direction = (0, -1)
        elif keys[pygame.K_DOWN]:
            new_direction = (0, 1)
        elif keys[pygame.K_LEFT]:
            new_direction = (-1, 0)
        elif keys[pygame.K_RIGHT]:
            new_direction = (1, 0)
            
        # Change direction if valid (not opposite of current direction)
        if new_direction != (0, 0):  # Not a no-op
            self._snake.change_direction(new_direction)
    
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision detection.
        
        This method handles snake movement, food consumption, and collision checks.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for food collision
        if self._collision.check_food_collision(self._snake, self._food):
            self._snake.grow()
            self._food.generate_food()
            self._score += 10
            
        # Check for self collision
        if self._collision.check_self_collision(self._snake):
            self._game_over = True
    
    def _draw_game_elements(self, screen: pygame.Surface) -> None:
        """
        Draw all game elements on the screen.
        
        Args:
            screen: The pygame surface to draw on
        """
        # Fill the screen with black background
        screen.fill((0, 0, 0))
        
        # Draw snake
        snake_segments = self._snake.get_segments()
        for segment in snake_segments:
            rect = pygame.Rect(
                segment[0] * self._cell_size[0],
                segment[1] * self._cell_size[1],
                self._cell_size[0],
                self._cell_size[1]
            )
            pygame.draw.rect(screen, (0, 255, 0), rect)  # Green snake
            
        # Draw food
        food_pos = self._food.get_position()
        food_rect = pygame.Rect(
            food_pos[0] * self._cell_size[0],
            food_pos[1] * self._cell_size[1],
            self._cell_size[0],
            self._cell_size[1]
        )
        pygame.draw.rect(screen, (255, 0, 0), food_rect)  # Red food
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self._game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._screen_size[0]//2, self._screen_size[1]//2))
            screen.blit(game_over_text, text_rect)
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method initializes pygame, handles events, updates game state,
        and renders the game until the user quits or the game ends.
        """
        # Initialize pygame
        pygame.init()
        
        # Create the game window
        screen = pygame.display.set_mode(self._screen_size)
        pygame.display.set_caption("Python Snake Game")
        
        # Set up the clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game_elements(screen)
            
            # Update the display
            pygame.display.flip()
            
            # Control the frame rate
            clock.tick(10)  # 10 FPS
            
        # Clean up
        pygame.quit()
        
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score
        """
        return self._score
        
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over
        
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake.reset()
        self._food.reset()
        self._score = 0
        self._game_over = False