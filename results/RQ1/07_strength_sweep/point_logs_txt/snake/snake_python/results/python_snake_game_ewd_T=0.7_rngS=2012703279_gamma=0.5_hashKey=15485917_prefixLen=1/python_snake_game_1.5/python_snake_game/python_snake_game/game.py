"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game logic.
    
    This class manages the game state, including the snake, food, and
    collision detection. It handles the game loop and user input.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The size of each snake segment in pixels
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._segment_size = segment_size
        
        # Initialize game objects
        self._snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2),
            segment_size=segment_size
        )
        self._food = Food(segment_size=segment_size)
        self._collision = Collision()
        
        # Generate initial food
        self._food.generate_food((screen_width, screen_height))
        
        # Game state
        self._game_over = False
        self._score = 0

    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score as an integer
        """
        return self._score

    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over

    def _handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        
        Processes keyboard input to change the snake's direction.
        """
        keys = pygame.key.get_pressed()
        
        # Define direction mappings
        direction_map = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Change direction based on pressed keys
        for key, direction in direction_map.items():
            if keys[key]:
                self._snake.change_direction(direction)
                break

    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision detection,
        and food consumption.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_occurred = self._collision.check_collision(
            self._snake, 
            self._food, 
            (self._screen_width, self._screen_height)
        )
        
        # Handle food consumption
        if not self._food.is_eaten:
            # Snake ate the food
            self._snake.grow()
            self._score += 10
            self._food.generate_food((self._screen_width, self._screen_height))
            
        # Check if game is over due to collision
        if collision_occurred:
            self._game_over = True

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Initializes Pygame, handles events, updates game state,
        and renders the game screen.
        
        Returns:
            A string indicating the game result ("game_over" or "quit")
        """
        # Initialize Pygame
        pygame.init()
        
        # Set up display
        screen = pygame.display.set_mode((self._screen_width, self._screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for consistent frame rate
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
                        
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw snake
            for segment in self._snake.segments:
                pygame.draw.rect(
                    screen, 
                    (0, 255, 0),  # Green color
                    pygame.Rect(segment[0], segment[1], self._segment_size, self._segment_size)
                )
            
            # Draw food
            if not self._food.is_eaten:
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
                
                restart_text = font.render("Press ESC to quit", True, (255, 255, 255))
                restart_rect = restart_text.get_rect(center=(self._screen_width//2, self._screen_height//2 + 50))
                screen.blit(restart_text, restart_rect)
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(10)  # 10 FPS
            
        # Clean up
        pygame.quit()
        
        # Return appropriate status
        if self._game_over:
            return "game_over"
        else:
            return "quit"