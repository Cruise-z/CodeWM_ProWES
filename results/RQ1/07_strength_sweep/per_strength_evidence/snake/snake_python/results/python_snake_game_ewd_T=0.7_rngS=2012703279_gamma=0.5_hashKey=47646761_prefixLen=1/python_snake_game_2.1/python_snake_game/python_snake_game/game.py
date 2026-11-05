"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, List
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game.
    
    This class manages the game state, including the snake, food, and
    collision detection. It handles the game loop and user input.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with screen dimensions and segment size.
        
        Args:
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            segment_size: The width and height of each snake segment
        """
        # Game configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Initialize game components
        self.snake = Snake(segment_size=segment_size)
        self.food = Food(grid_width=screen_width // segment_size,
                        grid_height=screen_height // segment_size,
                        segment_size=segment_size,
                        screen_width=screen_width,
                        screen_height=screen_height)
        self.collision = Collision(screen_width=screen_width,
                                  screen_height=screen_height,
                                  segment_size=segment_size)
        
        # Game state
        self.score = 0
        self.game_over = False
        self.clock = pygame.time.Clock()
        
        # Setup display
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
    def handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((1, 0))
    
    def update(self) -> None:
        """
        Update game state including snake movement and collision checking.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        snake_head = self.snake.head
        snake_body = self.snake.body
        food_position = self.food.get_position()
        
        collision, collision_type = self.collision.check_collision(
            snake_head, food_position, snake_body)
        
        # Handle different types of collisions
        if collision_type == 'boundary' or collision_type == 'self':
            self.game_over = True
        elif collision_type == 'food':
            # Grow snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 1
    
    def render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_segments():
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),
                pygame.Rect(
                    segment[0],
                    segment[1],
                    self.segment_size,
                    self.segment_size
                )
            )
        
        # Draw food
        food_pixel_pos = self.food.get_pixel_position()
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),
            pygame.Rect(
                food_pixel_pos[0],
                food_pixel_pos[1],
                self.segment_size,
                self.segment_size
            )
        )
        
        # Update display
        pygame.display.flip()
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game cycle of input, update, and render
        until the game is over.
        """
        running = True
        while running and not self.game_over:
            self.handle_input()
            self.update()
            self.render()
            self.clock.tick(10)  # Control game speed
            
        # Game over - show final score
        font = pygame.font.Font(None, 36)
        text = font.render(f"Game Over! Score: {self.score}", True, (255, 255, 255))
        text_rect = text.get_rect(center=(self.screen_width//2, self.screen_height//2))
        self.screen.blit(text, text_rect)
        pygame.display.flip()
        
        # Wait for a moment before quitting
        pygame.time.wait(3000)
        running = False