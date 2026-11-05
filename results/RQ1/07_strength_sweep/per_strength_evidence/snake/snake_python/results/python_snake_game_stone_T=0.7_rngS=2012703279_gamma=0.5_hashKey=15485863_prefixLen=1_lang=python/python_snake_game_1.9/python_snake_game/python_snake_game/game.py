"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the game lifecycle,
including initializing game components, handling user input, updating game
state, and rendering the game world.
"""

import pygame
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Manages the overall game state and execution flow.
    
    This class orchestrates the game components, handles user input,
    updates game state, and renders the game world.
    """
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 segment_size: int = 20,
                 initial_speed: int = 10) -> None:
        """
        Initialize the Game with specified parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment and food item in pixels
            initial_speed: Initial game speed (frames per second)
        """
        # Game configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        self.initial_speed = initial_speed
        
        # Game state
        self.screen: Optional[pygame.Surface] = None
        self.clock: Optional[pygame.time.Clock] = None
        self.snake: Optional[Snake] = None
        self.food: Optional[Food] = None
        self.score: int = 0
        self.game_over: bool = False
        self.speed: int = initial_speed
        
        # Initialize game components
        self._initialize_game()
        
    def _initialize_game(self) -> None:
        """Initialize pygame, screen, clock, and game objects."""
        # Initialize pygame
        pygame.init()
        
        # Create screen
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Create clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Create game objects
        initial_snake_pos = (self.screen_width // 2, self.screen_height // 2)
        self.snake = Snake(initial_snake_pos, self.segment_size)
        self.food = Food(
            self.screen_width // self.segment_size,
            self.screen_height // self.segment_size,
            self.segment_size
        )
        
    def _handle_events(self) -> None:
        """Handle pygame events including user input."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.game_over = True
            elif event.type == pygame.KEYDOWN:
                if not self.game_over:
                    # Handle arrow key inputs for direction changes
                    if event.key == pygame.K_UP:
                        self.snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction((1, 0))
                else:
                    # Restart game if spacebar is pressed after game over
                    if event.key == pygame.K_SPACE:
                        self._reset_game()
                        
    def _update_game_state(self) -> None:
        """Update the game state including snake movement and collision checks."""
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for food collision
        if Collision.check_food_collision(
            self.snake.head,
            self.food.position,
            self.segment_size
        ):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
            
            # Increase speed slightly with each food eaten
            self.speed = min(self.speed + 1, 20)
            
        # Check for wall collision
        if Collision.check_wall_collision(
            self.snake.head,
            self.screen_width,
            self.screen_height,
            self.segment_size
        ):
            self.game_over = True
            
        # Check for self collision
        if Collision.check_self_collision(self.snake.get_segments()):
            self.game_over = True
            
    def _render(self) -> None:
        """Render the game world to the screen."""
        if not self.screen:
            return
            
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_segments():
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
            
        # Draw food
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),  # Red color
            self.food.get_rect()
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press SPACE to restart", True, (255, 255, 255))
            
            # Center the text on screen
            game_over_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2 - 20))
            restart_rect = restart_text.get_rect(center=(self.screen_width//2, self.screen_height//2 + 20))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
            
        # Update display
        pygame.display.flip()
        
    def _reset_game(self) -> None:
        """Reset the game to its initial state."""
        self.snake.reset((self.screen_width // 2, self.screen_height // 2))
        self.food.generate_food()
        self.score = 0
        self.game_over = False
        self.speed = self.initial_speed
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, handling events,
        updating state, rendering graphics, and managing the game cycle.
        """
        running = True
        
        while running:
            # Handle events
            self._handle_events()
            
            # Update game state
            self._update_game_state()
            
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(self.speed)
            
            # Exit if window is closed
            if not pygame.display.get_init():
                running = False
                
        # Clean up pygame
        pygame.quit()