"""
Game orchestration module for the Python Snake Game.

This module implements the Game class which manages the overall game loop,
handles user input, updates game state, and renders the game components.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game.
    
    This class manages the game loop, handles user input, updates game state,
    and renders the visual elements of the game.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 grid_size: int = 20, initial_speed: int = 10) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_size: Size of grid cells in pixels
            initial_speed: Initial game speed (frames per second)
        """
        # Game window settings
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_size = grid_size
        self.initial_speed = initial_speed
        
        # Initialize game components
        self.snake = Snake(segment_size=grid_size)
        self.food = Food(grid_size=grid_size, screen_width=screen_width,
                         screen_height=screen_height)
        self.collision = Collision(screen_width=screen_width,
                                  screen_height=screen_height,
                                  grid_size=grid_size)
        
        # Game state
        self.score = 0
        self.game_over = False
        self.running = False
        
        # Initialize pygame display
        pygame.display.set_caption("Python Snake Game")
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        self.clock = pygame.time.Clock()
        
    def handle_input(self) -> None:
        """
        Handle user input for controlling the snake.
        
        Processes keyboard events to change snake direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if not self.game_over:
                    # Handle arrow key inputs for direction changes
                    if event.key == pygame.K_UP:
                        self.snake.change_direction((0, -self.grid_size))
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction((0, self.grid_size))
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction((-self.grid_size, 0))
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction((self.grid_size, 0))
                else:
                    # Restart game on spacebar after game over
                    if event.key == pygame.K_SPACE:
                        self.restart_game()
    
    def update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision detection.
        
        This method handles snake movement, food consumption, and collision checks.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Get current snake head and segments
        snake_head = self.snake.head
        snake_segments = self.snake.segments
        
        # Check for food collision
        if self.collision.check_food_collision(snake_head, self.food.position):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
            
        # Check for collisions (boundary and self)
        if (self.collision.check_boundary_collision(snake_head) or
            self.collision.check_self_collision(snake_head, snake_segments)):
            self.game_over = True
    
    def draw_game_elements(self) -> None:
        """
        Draw all game elements on the screen.
        
        Renders the snake, food, and score display.
        """
        # Fill the screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.segments:
            pygame.draw.rect(self.screen, (0, 255, 0),
                           pygame.Rect(segment[0], segment[1],
                                     self.grid_size, self.grid_size))
        
        # Draw food
        pygame.draw.rect(self.screen, (255, 0, 0),
                       self.food.get_rect())
        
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
            
            # Center the game over text
            game_over_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2 - 30))
            restart_rect = restart_text.get_rect(center=(self.screen_width//2, self.screen_height//2 + 30))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
        
        # Update the display
        pygame.display.flip()
    
    def restart_game(self) -> None:
        """
        Reset the game to its initial state.
        
        Clears score, resets snake and food positions, and sets game over flag to False.
        """
        self.snake.reset()
        self.food.reset()
        self.score = 0
        self.game_over = False
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game execution flow, handling input, updating state,
        rendering graphics, and managing the frame rate.
        """
        self.running = True
        
        while self.running:
            self.handle_input()
            self.update_game_state()
            self.draw_game_elements()
            
            # Control game speed
            self.clock.tick(self.initial_speed)
        
        # Clean up
        pygame.quit()