"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Main game class that orchestrates the game loop and components."""
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20, initial_speed: int = 10) -> None:
        """
        Initialize the game with its parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment in pixels
            initial_speed: Initial speed of the game (frames per second)
        """
        # Game window setup
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._segment_size = segment_size
        self._initial_speed = initial_speed
        
        # Initialize game components
        self._snake = Snake(segment_size=segment_size)
        self._food = Food(segment_size=segment_size, 
                         screen_width=screen_width, 
                         screen_height=screen_height)
        self._collision = Collision(segment_size=segment_size)
        
        # Game state
        self._score = 0
        self._game_over = False
        self._speed = initial_speed
        
    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score as integer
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
        
    def _handle_input(self) -> None:
        """
        Handle keyboard input for changing snake direction.
        
        Updates the snake's direction based on arrow key presses,
        while preventing 180-degree turns.
        """
        keys = pygame.key.get_pressed()
        current_direction = self._snake.direction
        
        # Define direction mappings
        direction_map = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Check for direction changes
        for key, direction in direction_map.items():
            if keys[key]:
                # Prevent 180-degree turns
                if (direction[0] * -1, direction[1] * -1) != current_direction:
                    self._snake.change_direction(direction)
                    break  # Only process one direction change per frame
    
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checks.
        
        This method moves the snake, checks for collisions with food and self,
        and updates the score and game state accordingly.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for food collision
        if self._collision.check_collision(self._snake.segments, self._food.position):
            # Grow the snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
            
            # Increase speed slightly with each food eaten
            self._speed = min(self._speed + 0.5, 20)
        
        # Check for self collision
        if self._collision.check_self_collision(self._snake.segments):
            self._game_over = True
    
    def _draw_game_elements(self, screen: pygame.Surface) -> None:
        """
        Draw all game elements on the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Fill screen with black background
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                screen, 
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._segment_size, self._segment_size)
            )
        
        # Draw food
        pygame.draw.rect(
            screen, 
            (255, 0, 0),  # Red color
            pygame.Rect(self._food.position[0], self._food.position[1], 
                       self._segment_size, self._segment_size)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self._game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._screen_width//2, self._screen_height//2))
            screen.blit(game_over_text, text_rect)
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method initializes Pygame, sets up the game window,
        and runs the game loop until the user closes the window
        or the game ends.
        """
        # Initialize Pygame
        pygame.init()
        
        # Create game window
        screen = pygame.display.set_mode((self._screen_width, self._screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Create clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        running = False
                    elif event.key == pygame.K_r and self._game_over:
                        # Reset game state when 'R' is pressed after game over
                        self._reset_game()
            
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game_elements(screen)
            
            # Control frame rate
            clock.tick(self._speed)
            
            # Update display
            pygame.display.flip()
        
        # Clean up
        pygame.quit()
    
    def _reset_game(self) -> None:
        """
        Reset the game state to initial conditions.
        
        This method resets the snake, food, score, and game over status
        to their initial values.
        """
        self._snake = Snake(segment_size=self._segment_size)
        self._food = Food(segment_size=self._segment_size, 
                         screen_width=self._screen_width, 
                         screen_height=self._screen_height)
        self._score = 0
        self._game_over = False
        self._speed = self._initial_speed