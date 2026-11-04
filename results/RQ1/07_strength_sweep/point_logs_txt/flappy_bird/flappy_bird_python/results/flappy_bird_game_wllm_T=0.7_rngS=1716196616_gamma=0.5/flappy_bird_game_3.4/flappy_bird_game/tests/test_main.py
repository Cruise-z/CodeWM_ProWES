"""
Test suite for the Flappy Bird game implementation.
This module tests the deterministic behavior of the game mechanics
using pytest.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_bird_initialization():
    """Test Bird initialization and basic properties."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Initial state
    assert bird.vy == 0.0
    
    # Flap should apply impulse
    bird.flap()
    assert bird.vy == -8.0  # Default flap_impulse


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Apply gravity
    bird.apply_gravity(0.5)
    assert bird.vy == 0.5
    
    # Apply gravity again
    bird.apply_gravity(0.5)
    assert bird.vy == 1.0


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Set velocity
    bird.vy = 5.0
    
    # Update position
    bird.update_position()
    assert bird.y == 305.0  # 300 + 5


def test_bird_bounds():
    """Test Bird bounding box calculation."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_pipe_initialization():
    """Test Pipe initialization and properties."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Move pipe
    pipe.move(-3.0)
    assert pipe.x == 197.0


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 125  # gap_y - gap_size/2 = 250 - 75
    assert gap_bottom == 375  # gap_y + gap_size/2 = 250 + 75


def test_pipe_body_regions():
    """Test Pipe body regions calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    
    # Upper pipe region
    assert upper_rect[0] == 200      # x
    assert upper_rect[1] == 0        # y
    assert upper_rect[2] == 50       # width
    assert upper_rect[3] == 125      # height (gap_y - gap_size/2)
    
    # Lower pipe region
    assert lower_rect[0] == 200      # x
    assert lower_rect[1] == 375      # y (gap_y + gap_size/2)
    assert lower_rect[2] == 50       # width
    assert lower_rect[3] == 225      # height (world_height - (gap_y + gap_size/2))


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
    from flappy_bird_game.collision import rects_intersect
    
    # Rectangles that intersect
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 10, 10)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Rectangles that don't intersect
    rect_a = (0, 0, 5, 5)
    rect_b = (10, 10, 5, 5)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Rectangles that touch but don't intersect
    rect_a = (0, 0, 5, 5)
    rect_b = (5, 0, 5, 5)
    assert rects_intersect(rect_a, rect_b) is False


def test_game_initialization():
    """Test Game initialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.score == 0
    assert game.state == "running"
    assert game.end_when_no_pipes is True


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_without_collision():
    """Test game step without collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Initial state
    state = game.get_state()
    assert state["score"] == 0
    assert state["game_over"] is False
    assert state["completed"] is False
    
    # Step the game
    game.step()
    
    # Verify state change
    state = game.get_state()
    assert state["score"] == 0
    assert state["game_over"] is False
    assert state["completed"] is False


def test_game_flap():
    """Test game flap functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initially bird should have zero velocity
    assert game.bird.vy == 0.0
    
    # Flap
    game.flap()
    
    # Bird should now have negative velocity
    assert game.bird.vy == -8.0


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Change game state
    game.score = 10
    game.state = "game_over"
    
    # Reset
    game.reset()
    
    # Check reset conditions
    assert game.score == 0
    assert game.state == "running"
    assert game.pipes == []
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.bird.vy == 0.0


def test_game_boundary_collision():
    """Test game boundary collision detection."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Set bird to hit bottom boundary
    game.bird.y = 600  # At the bottom edge
    
    # Step to trigger collision check
    game.step()
    
    # Should detect collision and game over
    state = game.get_state()
    assert state["game_over"] is True
    assert game.bird.collided is True


def test_game_pipe_scoring():
    """Test pipe scoring when bird passes through."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=100, width=50, gap_y=250, gap_size=150)
    
    # Move bird past pipe
    game.bird.x = 125  # Past the pipe's x position
    
    # Step to trigger scoring check
    game.step()
    
    # Check score
    state = game.get_state()
    assert state["score"] == 1
    assert pipe.scored is True


def test_game_completion():
    """Test game completion when no active pipes and configured."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Set to not end when no pipes (but we'll simulate this scenario)
    game.end_when_no_pipes = True
    
    # No pipes, should be completed if configured that way
    game.step()
    
    # With no pipes, if end_when_no_pipes=True, should be completed
    state = game.get_state()
    assert state["completed"] is True


def test_deterministic_behavior():
    """Test that the game behaves deterministically."""
    # Create two identical games
    game1 = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game2 = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add same pipes to both
    game1.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    game2.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Step both games
    game1.step()
    game2.step()
    
    # Check that states match
    state1 = game1.get_state()
    state2 = game2.get_state()
    
    assert state1["score"] == state2["score"]
    assert state1["game_over"] == state2["game_over"]
    assert state1["completed"] == state2["completed"]
    assert game1.bird.x == game2.bird.x
    assert game1.bird.y == game2.bird.y
    assert game1.bird.vy == game2.bird.vy