"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Manages the overall game state and controls the game loop.
    
    This class orchestrates the interaction between the snake, food,
    and collision detection systems to run the complete Snake Game.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 initial_snake_position: Tuple[int, int] = (400, 300),
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with default settings.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            initial_snake_position: Initial position of the snake's head
            segment_size: Size of each snake and food segment in pixels
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._segment_size = segment_size
        
        # Initialize game objects
        self._snake = Snake(initial_snake_position, segment_size)
        self._food = Food(segment_size)
        self._collision = Collision()
        
        # Generate initial food
        self._food.generate_food(screen_width, screen_height)
        
        # Game state
        self._game_over = False
        self._score = 0
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string describing the final game status
        """
        # Initialize pygame
        pygame.init()
        
        # Set up the display
        screen = pygame.display.set_mode((self._screen_width, self._screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for consistent frame rate
        clock = pygame.time.Clock()
        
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
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
            
            # Move the snake
            self._snake.move()
            
            # Check for collisions
            collision_type = self._collision.check_collision(
                self._snake, 
                self._food, 
                (self._screen_width, self._screen_height)
            )
            
            # Handle different collision types
            if collision_type == "food":
                # Snake ate food
                self._snake.grow()
                self._score += 1
                self._food.mark_eaten()
                self._food.generate_food(self._screen_width, self._screen_height)
            elif collision_type == "boundary" or collision_type == "self":
                # Game over condition
                self._game_over = True
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw snake
            for segment in self._snake.body:
                pygame.draw.rect(
                    screen, 
                    (0, 255, 0),  # Green color
                    pygame.Rect(segment[0], segment[1], self._segment_size, self._segment_size)
                )
            
            # Draw food
            if not self._food.is_eaten():
                pygame.draw.rect(
                    screen, 
                    (255, 0, 0),  # Red color
                    pygame.Rect(self._food.position[0], self._food.position[1], 
                              self._segment_size, self._segment_size)
                )
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        
        # Return game status
        if self._game_over:
            return f"Game Over! Final Score: {self._score}"
        else:
            return "Game exited normally"
    
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score
        """
        return self._score
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise
        """
        return self._game_over