"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, user input processing,
and coordination between game entities.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the main game logic and flow.
    
    This class manages the game state, handles user input,
    updates game entities, and controls the game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 grid_width: int = 40, grid_height: int = 30) -> None:
        """
        Initialize the game with specified dimensions.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_width: Number of grid cells horizontally
            grid_height: Number of grid cells vertically
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_width = grid_width
        self.grid_height = grid_height
        
        # Calculate grid cell size based on screen dimensions
        self.cell_size = min(screen_width // grid_width, screen_height // grid_height)
        
        # Initialize game entities
        self.snake = Snake(
            initial_position=(grid_width // 2 * self.cell_size, grid_height // 2 * self.cell_size),
            segment_size=self.cell_size
        )
        self.food = Food(
            grid_size=(grid_width, grid_height),
            segment_size=self.cell_size
        )
        
        # Game state
        self.score = 0
        self.game_over = False
        self.running = False
        
        # Setup pygame
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
        # Set up game grid
        self.grid_size_tuple = (grid_width, grid_height)
        self.boundaries = (screen_width, screen_height)

    def handle_input(self) -> None:
        """
        Process user input for controlling the snake.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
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
                        self.restart_game()

    def update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checks.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check collisions
        snake_head = self.snake.head
        snake_segments = self.snake.segments
        food_position = self.food.position
        
        # Check if snake ate food
        if Collision.check_snake_food_collision(snake_head, food_position):
            self.snake.grow()
            self.score += 10
            self.food.generate_food(snake_segments)
            
        # Check for collisions
        if (Collision.check_boundary_collision(snake_head, self.boundaries) or 
            Collision.check_self_collision(snake_segments)):
            self.game_over = True

    def draw_game_elements(self) -> None:
        """
        Draw all game elements on the screen.
        """
        # Fill the screen with background color
        self.screen.fill((0, 0, 0))  # Black background
        
        # Draw snake
        for segment in self.snake.segments:
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.cell_size, self.cell_size)
            )
        
        # Draw food
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),  # Red color
            pygame.Rect(self.food.position[0], self.food.position[1], self.cell_size, self.cell_size)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message if applicable
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press SPACE to restart", True, (255, 255, 255))
            
            # Center the text
            game_over_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2-20))
            restart_rect = restart_text.get_rect(center=(self.screen_width//2, self.screen_height//2+30))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
        
        # Update the display
        pygame.display.flip()

    def restart_game(self) -> None:
        """
        Reset the game state to start a new game.
        """
        self.snake = Snake(
            initial_position=(self.grid_width // 2 * self.cell_size, self.grid_height // 2 * self.cell_size),
            segment_size=self.cell_size
        )
        self.food = Food(
            grid_size=self.grid_size_tuple,
            segment_size=self.cell_size
        )
        self.score = 0
        self.game_over = False

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game status ("running" or "quit")
        """
        self.running = True
        
        while self.running:
            self.handle_input()
            self.update_game_state()
            self.draw_game_elements()
            self.clock.tick(10)  # Control game speed (10 FPS)
            
        return "quit"